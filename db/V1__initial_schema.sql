-- =====================================================================
--  OLLO · Real-time supervision for HTST milk pasteurization
--  ("ollo" means "eye" in Galician)
--  FULL database script · schema + seed data (single file)
--  Engine: MySQL 8.0 or later (compatible with MariaDB 10.6+)
--
--  This file builds the whole database from scratch. It is the V1
--  schema with the alarm limits and holding-tube volume decided on
--  3 Nov 2026 already baked into the seed data, so there is no need
--  for a separate V2 UPDATE script.
--
--  Design rules:
--    · All timestamps are stored in UTC. The frontend converts them
--      to local time.
--    · Users and sensors are never deleted, only deactivated (column
--      "active"), so readings and alarms stay traceable.
--    · Ranges, units and alarm limits live in the "sensor" table,
--      never hard-coded.
--    · Foreign keys use InnoDB's default behaviour (RESTRICT): a row
--      with dependent data cannot be deleted (e.g. a sensor with
--      readings).
--    · Names that are SQL keywords are avoided ("user", "event",
--      "limit", "key"), so the schema is portable and safe for ORMs.
-- =====================================================================
 
-- Development only: uncomment to rebuild the database from scratch.
-- DROP DATABASE IF EXISTS ollo;
 
CREATE DATABASE IF NOT EXISTS ollo
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
 
USE ollo;
 
-- Makes CURRENT_TIMESTAMP defaults in this session UTC.
-- The API will also open its connections in UTC.
SET time_zone = '+00:00';
 
 
-- ---------------------------------------------------------------------
--  APP_USER · People who use the application
-- ---------------------------------------------------------------------
CREATE TABLE app_user (
  id             INT UNSIGNED  NOT NULL AUTO_INCREMENT,
  username       VARCHAR(50)   NOT NULL,
  password_hash  VARCHAR(100)  NOT NULL COMMENT 'BCrypt hash, never the plain password',
  full_name      VARCHAR(100)  NOT NULL,
  email          VARCHAR(150)  NULL,
  role           ENUM('OPERATOR', 'SUPERVISOR', 'ADMIN') NOT NULL DEFAULT 'OPERATOR',
  active         BOOLEAN       NOT NULL DEFAULT TRUE,
  created_at     DATETIME(3)   NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  CONSTRAINT pk_app_user          PRIMARY KEY (id),
  CONSTRAINT uk_app_user_username UNIQUE (username),
  CONSTRAINT uk_app_user_email    UNIQUE (email)
) ENGINE = InnoDB COMMENT = 'Application users and their role';
 
 
-- ---------------------------------------------------------------------
--  DEVICE · Each ESP32 (or the simulator) that publishes data
-- ---------------------------------------------------------------------
CREATE TABLE device (
  id            INT UNSIGNED  NOT NULL AUTO_INCREMENT,
  code          VARCHAR(50)   NOT NULL COMMENT 'Matches the "device" field of the MQTT message',
  name          VARCHAR(100)  NOT NULL,
  location      VARCHAR(100)  NULL,
  description   VARCHAR(255)  NULL,
  online        BOOLEAN       NOT NULL DEFAULT FALSE COMMENT 'Updated by the API (messages and MQTT Last Will)',
  last_seen_at  DATETIME(3)   NULL,
  active        BOOLEAN       NOT NULL DEFAULT TRUE,
  created_at    DATETIME(3)   NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  CONSTRAINT pk_device      PRIMARY KEY (id),
  CONSTRAINT uk_device_code UNIQUE (code)
) ENGINE = InnoDB COMMENT = 'Field devices that publish readings';
 
 
-- ---------------------------------------------------------------------
--  SENSOR · Instrument or calculated variable of a device
--  · Limits follow the LL / L / H / HH convention of industrial alarm
--    management (low-low, low, high, high-high). Any of them can be
--    NULL when that level does not apply.
--  · source = MEASURED: the device sends it.
--    source = CALCULATED: the API derives it from other readings; for
--    these, range_min/range_max are only the chart scale and quality
--    is inherited from the source reading.
-- ---------------------------------------------------------------------
CREATE TABLE sensor (
  id          INT UNSIGNED   NOT NULL AUTO_INCREMENT,
  device_id   INT UNSIGNED   NOT NULL,
  tag         VARCHAR(20)    NOT NULL COMMENT 'P&ID tag: TT-101, PT-101, FT-101...',
  name        VARCHAR(100)   NOT NULL,
  type        ENUM('TEMPERATURE', 'PRESSURE', 'FLOW', 'TIME') NOT NULL,
  source      ENUM('MEASURED', 'CALCULATED') NOT NULL DEFAULT 'MEASURED',
  unit        VARCHAR(10)    NOT NULL,
  range_min   DECIMAL(10,3)  NOT NULL COMMENT 'Instrument measuring range',
  range_max   DECIMAL(10,3)  NOT NULL,
  limit_ll    DECIMAL(10,3)  NULL COMMENT 'Low-low',
  limit_l     DECIMAL(10,3)  NULL COMMENT 'Low',
  limit_h     DECIMAL(10,3)  NULL COMMENT 'High',
  limit_hh    DECIMAL(10,3)  NULL COMMENT 'High-high',
  active      BOOLEAN        NOT NULL DEFAULT TRUE,
  created_at  DATETIME(3)    NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  CONSTRAINT pk_sensor        PRIMARY KEY (id),
  CONSTRAINT uk_sensor_tag    UNIQUE (tag),
  CONSTRAINT fk_sensor_device FOREIGN KEY (device_id) REFERENCES device (id),
  CONSTRAINT ck_sensor_range  CHECK (range_min < range_max),
  CONSTRAINT ck_sensor_limits CHECK (
        (limit_ll IS NULL OR limit_l  IS NULL OR limit_ll <= limit_l)
    AND (limit_l  IS NULL OR limit_h  IS NULL OR limit_l  <  limit_h)
    AND (limit_h  IS NULL OR limit_hh IS NULL OR limit_h  <= limit_hh)
    AND (limit_ll IS NULL OR limit_hh IS NULL OR limit_ll <  limit_hh)
  )
) ENGINE = InnoDB COMMENT = 'Instruments and calculated variables, with ranges and alarm limits';
 
 
-- ---------------------------------------------------------------------
--  READING · Measurement history (the table that grows the most)
--  · The unique key (sensor_id, measured_at) does two jobs:
--      1) it is the index for querying one sensor by time range,
--         the main query of the system;
--      2) it rejects duplicates when MQTT redelivers a message
--         (QoS 1 means "at least once").
--  · quality follows the OPC UA categories. An impossible value (the
--    DS18B20 returns -127 when it is not detected) or a value outside
--    the instrument range is stored as BAD, so it neither raises
--    alarms nor distorts charts.
-- ---------------------------------------------------------------------
CREATE TABLE reading (
  id              BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT,
  sensor_id       INT UNSIGNED     NOT NULL,
  measured_value  DECIMAL(10,3)    NOT NULL,
  quality         ENUM('GOOD', 'UNCERTAIN', 'BAD') NOT NULL DEFAULT 'GOOD',
  measured_at     DATETIME(3)      NOT NULL COMMENT 'Time of measurement (UTC), from the message',
  received_at     DATETIME(3)      NOT NULL DEFAULT CURRENT_TIMESTAMP(3) COMMENT 'Time the API stored it',
  CONSTRAINT pk_reading             PRIMARY KEY (id),
  CONSTRAINT uk_reading_sensor_time UNIQUE (sensor_id, measured_at),
  CONSTRAINT fk_reading_sensor      FOREIGN KEY (sensor_id) REFERENCES sensor (id)
) ENGINE = InnoDB COMMENT = 'Sensor measurement history';
 
 
-- ---------------------------------------------------------------------
--  ALARM · Each time a sensor crosses a limit
--  States (derived from the timestamps, not stored), as in industrial
--  alarm management (ISA-18.2):
--    · active, unacknowledged   -> cleared_at NULL, acknowledged_at NULL
--    · active, acknowledged     -> cleared_at NULL, acknowledged
--    · cleared, unacknowledged  -> cleared_at set, not acknowledged
--    · closed                   -> cleared and acknowledged
-- ---------------------------------------------------------------------
CREATE TABLE alarm (
  id               BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT,
  sensor_id        INT UNSIGNED     NOT NULL,
  limit_type       ENUM('LL', 'L', 'H', 'HH') NOT NULL,
  priority         ENUM('LOW', 'MEDIUM', 'HIGH', 'CRITICAL') NOT NULL,
  message          VARCHAR(255)     NOT NULL,
  trigger_value    DECIMAL(10,3)    NOT NULL COMMENT 'Value that raised the alarm',
  limit_value      DECIMAL(10,3)    NOT NULL COMMENT 'Limit in force at that moment',
  raised_at        DATETIME(3)      NOT NULL,
  cleared_at       DATETIME(3)      NULL COMMENT 'NULL = the condition is still present',
  acknowledged_at  DATETIME(3)      NULL,
  acknowledged_by  INT UNSIGNED     NULL,
  ack_comment      VARCHAR(255)     NULL COMMENT 'Operator note when acknowledging',
  CONSTRAINT pk_alarm        PRIMARY KEY (id),
  CONSTRAINT fk_alarm_sensor FOREIGN KEY (sensor_id) REFERENCES sensor (id),
  CONSTRAINT fk_alarm_user   FOREIGN KEY (acknowledged_by) REFERENCES app_user (id),
  CONSTRAINT ck_alarm_times  CHECK (cleared_at IS NULL OR cleared_at >= raised_at),
  CONSTRAINT ck_alarm_ack    CHECK ((acknowledged_at IS NULL) = (acknowledged_by IS NULL)),
  INDEX idx_alarm_sensor_time (sensor_id, raised_at),
  INDEX idx_alarm_pending     (cleared_at, acknowledged_at)
) ENGINE = InnoDB COMMENT = 'Process alarms and their life cycle';
 
 
-- ---------------------------------------------------------------------
--  EVENT_LOG · Audit trail: who did what and when
--  (logins, limit changes, communication losses, demo scenarios...)
-- ---------------------------------------------------------------------
CREATE TABLE event_log (
  id           BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT,
  occurred_at  DATETIME(3)      NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  event_type   ENUM('SYSTEM', 'COMMUNICATION', 'USER', 'CONFIGURATION', 'ALARM') NOT NULL,
  description  VARCHAR(255)     NOT NULL,
  user_id      INT UNSIGNED     NULL,
  device_id    INT UNSIGNED     NULL,
  CONSTRAINT pk_event_log        PRIMARY KEY (id),
  CONSTRAINT fk_event_log_user   FOREIGN KEY (user_id) REFERENCES app_user (id),
  CONSTRAINT fk_event_log_device FOREIGN KEY (device_id) REFERENCES device (id),
  INDEX idx_event_log_time (occurred_at)
) ENGINE = InnoDB COMMENT = 'System audit trail';
 
 
-- ---------------------------------------------------------------------
--  PROCESS_PARAMETER · Configurable process constants per device
-- ---------------------------------------------------------------------
CREATE TABLE process_parameter (
  id           INT UNSIGNED   NOT NULL AUTO_INCREMENT,
  device_id    INT UNSIGNED   NOT NULL,
  param_key    VARCHAR(50)    NOT NULL,
  param_value  DECIMAL(10,3)  NOT NULL,
  unit         VARCHAR(10)    NOT NULL,
  description  VARCHAR(255)   NULL,
  updated_at   DATETIME(3)    NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
  CONSTRAINT pk_process_parameter        PRIMARY KEY (id),
  CONSTRAINT uk_process_parameter_key    UNIQUE (device_id, param_key),
  CONSTRAINT fk_process_parameter_device FOREIGN KEY (device_id) REFERENCES device (id)
) ENGINE = InnoDB COMMENT = 'Configurable process constants';
 
 
-- =====================================================================
--  VIEWS
-- =====================================================================
 
-- Latest value of every active sensor: feeds the live dashboard.
CREATE OR REPLACE VIEW v_latest_reading AS
SELECT
  s.id          AS sensor_id,
  s.tag,
  s.name,
  s.type,
  s.source,
  s.unit,
  d.code        AS device_code,
  d.online,
  r.measured_value,
  r.quality,
  r.measured_at
FROM sensor s
JOIN device d ON d.id = s.device_id
LEFT JOIN reading r ON r.id = (
  SELECT r2.id
  FROM reading r2
  WHERE r2.sensor_id = s.id
  ORDER BY r2.measured_at DESC
  LIMIT 1
)
WHERE s.active = TRUE;
 
-- Alarms the operator must see: active ones, plus cleared ones that
-- nobody has acknowledged yet.
CREATE OR REPLACE VIEW v_pending_alarm AS
SELECT
  a.id,
  s.tag,
  s.name        AS sensor_name,
  a.limit_type,
  a.priority,
  a.message,
  a.trigger_value,
  a.limit_value,
  s.unit,
  a.raised_at,
  a.cleared_at,
  a.acknowledged_at,
  CASE
    WHEN a.cleared_at IS NULL AND a.acknowledged_at IS NULL THEN 'ACTIVE_UNACKNOWLEDGED'
    WHEN a.cleared_at IS NULL                               THEN 'ACTIVE_ACKNOWLEDGED'
    ELSE                                                         'CLEARED_UNACKNOWLEDGED'
  END AS state
FROM alarm a
JOIN sensor s ON s.id = a.sensor_id
WHERE a.cleared_at IS NULL OR a.acknowledged_at IS NULL;
 
 
-- =====================================================================
--  SEED DATA · HTST pasteurizer of the demo rig
--  Alarm limits are the values decided on 3 Nov 2026. Criterion: the
--  ALARM fires at the real limit (HH / LL) and the WARNING a little
--  inside it (H / L), to warn before the process is out of spec.
--  Users are not created here: the API creates the initial admin on
--  first start, with the password already hashed with BCrypt.
--
--  RT-101 (holding time) is calculated by the API for every FT-101
--  reading:  RT-101 [s] = holding tube volume [L] / flow [L/min] × 60
--    · Not calculated when flow < 0.1 L/min (no product is flowing).
--    · Its quality is the quality of the FT-101 reading it comes from.
--    · LL = 15 s is the legal minimum for HTST pasteurization
--      (72 °C for 15 s, Regulation (EC) No 853/2004).
--  The holding tube is part of the virtual plant: 6.28 L gives 29.9 s
--  at 12.6 L/min, and the maximum flow that still guarantees 15 s is
--  6.28 / 15 × 60 = 25.1 L/min, in line with the HH limit of FT-101
--  (25 L/min), the hard flow alarm.
-- =====================================================================
INSERT INTO device (code, name, location, description)
VALUES ('esp32-htst-01', 'HTST pasteurizer - Line 1', 'Process room',
        'Demo rig ESP32 (the simulator stands in until the hardware is ready)');
 
INSERT INTO sensor
  (device_id, tag, name, type, source, unit,
   range_min, range_max, limit_ll, limit_l, limit_h, limit_hh)
VALUES
  ((SELECT id FROM device WHERE code = 'esp32-htst-01'),
   'TT-101', 'Holding tube outlet temperature', 'TEMPERATURE', 'MEASURED', '°C',
   0, 100, 72.0, 72.5, 74.5, 75.0),
  ((SELECT id FROM device WHERE code = 'esp32-htst-01'),
   'PT-101', 'Product discharge pressure', 'PRESSURE', 'MEASURED', 'bar',
   0, 10, 2.0, 2.3, 3.6, 3.9),
  ((SELECT id FROM device WHERE code = 'esp32-htst-01'),
   'FT-101', 'Product flow rate', 'FLOW', 'MEASURED', 'L/min',
   0, 30, 5.0, 8.0, 23.5, 25.0),
  ((SELECT id FROM device WHERE code = 'esp32-htst-01'),
   'RT-101', 'Holding time in the holding tube', 'TIME', 'CALCULATED', 's',
   0, 60, 15.0, 16.0, NULL, NULL);
 
INSERT INTO process_parameter (device_id, param_key, param_value, unit, description)
VALUES ((SELECT id FROM device WHERE code = 'esp32-htst-01'),
        'holding_tube_volume', 6.280, 'L',
        'Internal volume of the holding tube; RT-101 = volume / flow');
 
 
-- =====================================================================
--  CHECK (optional, read only)
--  Maximum flow that guarantees the minimum holding time (15 s),
--  against the HH limit of FT-101. Both columns should be close:
--  the flow that just loses the 15 s is the hard flow alarm.
-- =====================================================================
SELECT
  ROUND(p.param_value / rt.limit_ll * 60, 2) AS max_flow_l_min,
  ft.limit_hh                                AS ft101_limit_hh
FROM process_parameter p
JOIN sensor rt ON rt.tag = 'RT-101'
JOIN sensor ft ON ft.tag = 'FT-101'
WHERE p.param_key = 'holding_tube_volume';
 
-- To change the volume of the virtual holding tube:
-- UPDATE process_parameter SET param_value = 6.280 WHERE param_key = 'holding_tube_volume';
 
 
-- =====================================================================
--  API DATABASE USER (run once as root, if it does not exist yet)
--  The application must never connect as root. Keep the password in
--  an environment variable, never in the code or in Git.
-- =====================================================================
-- CREATE USER 'ollo_app'@'localhost' IDENTIFIED BY 'change_this_password';
-- GRANT SELECT, INSERT, UPDATE ON ollo.* TO 'ollo_app'@'localhost';