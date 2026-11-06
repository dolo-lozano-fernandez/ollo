package com.ollo.api.model;

/** Tipo de evento registrado en la auditoría (SYSTEM, COMMUNICATION, USER, CONFIGURATION, ALARM). */
public enum EventType {USER_LOGIN,
    USER_LOGOUT,
    DEVICE_STATE_CHANGE,
    ALARM_RAISED,
    ALARM_ACKNOWLEDGED,
    SYSTEM_CONFIG_CHANGE
}
