ALTER TABLE event_log
    MODIFY COLUMN event_type ENUM(
        'USER_LOGIN',
        'USER_CREATED',
        'ALARM_RAISED',
        'ALARM_ACKNOWLEDGED',
        'ALARM_CLEARED',
        'DEVICE_STATE_CHANGE',
        'SYSTEM_CONFIG_CHANGE',
        'USER_DEACTIVATED'
    ) NOT NULL;