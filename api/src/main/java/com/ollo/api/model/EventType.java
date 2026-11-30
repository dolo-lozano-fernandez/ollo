package com.ollo.api.model;

/** Tipo de evento registrado en la auditoría (SYSTEM, COMMUNICATION, USER, CONFIGURATION, ALARM). */
public enum EventType {
    USER_LOGIN,
    USER_CREATED,
    USER_DEACTIVATED
,    ALARM_RAISED,
    ALARM_ACKNOWLEDGED,
    ALARM_CLEARED,
    DEVICE_STATE_CHANGE,
    SYSTEM_CONFIG_CHANGE
}