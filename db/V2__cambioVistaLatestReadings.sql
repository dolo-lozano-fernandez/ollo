CREATE OR REPLACE VIEW v_latest_reading AS
SELECT
  s.id          AS sensor_id,
  s.tag,
  s.name,
  s.type,
  s.source,
  s.unit,
  s.limit_ll,          -- nuevo
  s.limit_l,           -- nuevo
  s.limit_h,           -- nuevo
  s.limit_hh,          -- nuevo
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