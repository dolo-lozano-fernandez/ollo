package com.ollo.api.service;

/**
 * Servicio del estado de conexión del equipo de campo (en línea / sin conexión).
 */
public interface DeviceStatusService {
    /**
     * Actualiza el estado de conexión del equipo a partir del mensaje recibido por MQTT.
     *
     * @param status estado recibido ({@code "online"} para en línea; cualquier otro valor se considera sin conexión).
     */
    void updateStatus(String status);

    /**
     * Indica si el equipo está en línea en este momento.
     *
     * @return {@code true} si el equipo está en línea, {@code false} si está sin conexión.
     */

    boolean isOnline();
}
