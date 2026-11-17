-- =====================================================================
--  OLLO · Real-time supervision for HTST milk pasteurization
--  ("ollo" means "eye" in Galician)
--  Database schema · version 1
--  Engine: MySQL 8.0 or later (compatible with MariaDB 10.6+)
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
--  SENSOR
-- ---------------------------------------------------------------------
CREATE TABLE sensor (
  id          INT UNSIGNED   NOT NULL AUTO_INCREMENT,
  device_id   INT UNSIGNED   NOT NULL,
  tag         VARCHAR(20)    NOT NULL COMMENT 'P&ID tag: TT-101, PT-101, FT-101...',
  name        VARCHAR(100)   NOT NULL,
  type        ENUM('TEMPERATURE', 'PRESSURE', 'FLOW', 'TIME') NOT NULL,
  source      ENUM('MEASURED', 'CALCULATED') NOT NULL DEFAULT 'MEASURED',
  unit        VARCHAR(10)    NOT NULL,
  range_min   DECIMAL(10,3)  NOT NULL,
  range_max   DECIMAL(10,3)  NOT NULL,
  limit_ll    DECIMAL(10,3)  NULL,
  limit_l     DECIMAL(10,3)  NULL,
  limit_h     DECIMAL(10,3)  NULL,
  limit_hh    DECIMAL(10,3)  NULL,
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
) ENGINE = InnoDB COMMENT = 'Instruments and calculated variables';


-- ---------------------------------------------------------------------
--  READING
-- ---------------------------------------------------------------------
CREATE TABLE reading (
  id              BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT,
  sensor_id       INT UNSIGNED     NOT NULL,
  measured_value  DECIMAL(10,3)    NOT NULL,
  quality         ENUM('GOOD', 'UNCERTAIN', 'BAD') NOT NULL DEFAULT 'GOOD',
  measured_at     DATETIME(3)      NOT NULL,
  received_at     DATETIME(3)      NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  CONSTRAINT pk_reading             PRIMARY KEY (id),
  CONSTRAINT uk_reading_sensor_time UNIQUE (sensor_id, measured_at),
  CONSTRAINT fk_reading_sensor      FOREIGN KEY (sensor_id) REFERENCES sensor (id)
) ENGINE = InnoDB COMMENT = 'Sensor measurement history';


-- ---------------------------------------------------------------------
--  ALARM
-- ---------------------------------------------------------------------
CREATE TABLE alarm (
  id               BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT,
  sensor_id        INT UNSIGNED     NOT NULL,
  limit_type       ENUM('LL', 'L', 'H', 'HH') NOT NULL,
  priority         ENUM('LOW', 'MEDIUM', 'HIGH', 'CRITICAL') NOT NULL,
  message          VARCHAR(255)     NOT NULL,
  trigger_value    DECIMAL(10,3)    NOT NULL,
  limit_value      DECIMAL(10,3)    NOT NULL,
  raised_at        DATETIME(3)      NOT NULL,
  cleared_at       DATETIME(3)      NULL,
  acknowledged_at  DATETIME(3)      NULL,
  acknowledged_by  INT UNSIGNED     NULL,
  ack_comment      VARCHAR(255)     NULL,
  CONSTRAINT pk_alarm        PRIMARY KEY (id),
  CONSTRAINT fk_alarm_sensor FOREIGN KEY (sensor_id) REFERENCES sensor (id),
  CONSTRAINT fk_alarm_user   FOREIGN KEY (acknowledged_by) REFERENCES app_user (id),
  CONSTRAINT ck_alarm_times  CHECK (cleared_at IS NULL OR cleared_at >= raised_at),
  CONSTRAINT ck_alarm_ack    CHECK ((acknowledged_at IS NULL) = (acknowledged_by IS NULL)),
  INDEX idx_alarm_sensor_time (sensor_id, raised_at),
  INDEX idx_alarm_pending     (cleared_at, acknowledged_at)
) ENGINE = InnoDB COMMENT = 'Process alarms and their life cycle';


-- ---------------------------------------------------------------------
--  EVENT_LOG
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
--  PROCESS_PARAMETER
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
--  Limits are the ones agreed on 3 Nov 2026:
--    TT-101  72 / 72.5 / 74.5 / 75   (HTST range 72-75 °C, EC 853/2004)
--    PT-101  2.0 / 2.3 / 3.6 / 3.9   (operating 2-4 kg/cm2 → bar)
--    FT-101  5 / 8 / 23.5 / 25       (upper from max flow for 15 s)
--    RT-101  15 / 16 / - / -         (minimum legal holding time)
--  Holding tube volume = 6.28 L  (Ø 50 mm × 3.2 m, assumption).
--  Max flow for 15 s = 6.28 / 15 × 60 = 25.1 L/min  (matches FT-101 HH).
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