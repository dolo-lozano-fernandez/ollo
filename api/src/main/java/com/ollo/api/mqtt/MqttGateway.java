package com.ollo.api.mqtt;

import java.nio.charset.StandardCharsets;

import com.ollo.api.service.DeviceStatusService;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.service.ReadingService;

import jakarta.annotation.PreDestroy;
import tools.jackson.databind.ObjectMapper;


/**
 * Pasarela MQTT del sistema: recibe datos y envía órdenes.
 *
 * Se suscribe al topic de lecturas y, por cada mensaje, lo deserializa a
 * {@link ReadingRequestDto} y lo pasa al {@link ReadingService} para su
 * ingesta. También recibe el estado de conexión del equipo (online/offline)
 * y publica las órdenes de escenario de la demostración. Es la entrada
 * principal de datos del sistema cuando los dispositivos (ESP32 o simulador)
 * publican sus lecturas.
 */
@Component
public class MqttGateway {

    private final ReadingService readingService;
    private final DeviceStatusService deviceStatusService;
    private MqttClient client;
    private final String brokerUrl;
    private final String clientId;
    private final String topic;
    private final ObjectMapper objectMapper;
    private static final Logger log = LoggerFactory.getLogger(MqttGateway.class);
    private static final String SCENARIO_TOPIC = "ollo/sim/scenario";
    private static final String STATUS_TOPIC = "ollo/sim/status";




    public MqttGateway(ReadingService readingService,
                       ObjectMapper objectMapper,
                       @Value("${ollo.mqtt.broker-url}") String brokerUrl,
                       @Value("${ollo.mqtt.client-id}") String clientId,
                       @Value("${ollo.mqtt.topic}") String topic,DeviceStatusService deviceStatusService) {
        this.readingService = readingService;
        this.brokerUrl = brokerUrl;
        this.clientId = clientId;
        this.topic = topic;
        this.objectMapper = objectMapper;
        this.deviceStatusService = deviceStatusService;
    }


    /**
     * Se conecta al broker MQTT cuando la aplicación ha terminado de arrancar y se
     * suscribe, con QoS 1, al topic de lecturas y al de estado del equipo. La
     * conexión se reintenta automáticamente si se pierde ({@code automaticReconnect}).
     */
    @EventListener(ApplicationReadyEvent.class)
    public void connect() {
        try {

            client = new MqttClient(brokerUrl, clientId, new MemoryPersistence());
            MqttConnectOptions options = new MqttConnectOptions();
            options.setAutomaticReconnect(true);
            options.setCleanSession(false);

            client.connect(options);

            client.subscribe(topic, 1, this::handleMessage);
            client.subscribe(STATUS_TOPIC,1,this::handleStatus);

            log.info("Connected to MQTT broker {} and subscribed to {}", brokerUrl, topic);

        } catch (MqttException e) {
            log.error("Could not connect to MQTT broker {}: {}", brokerUrl, e.getMessage());
        }
    }


        /**
     * Callback invocado por el cliente MQTT por cada mensaje recibido.
     * Convierte el JSON a {@link ReadingRequestDto} y lo pasa al servicio
     * de ingesta. Si la deserialización o la ingesta fallan, el mensaje
     * se descarta con un aviso en el log para que la pérdida no detenga
     * el flujo.
     *
     * @param topic   topic del que llega el mensaje.
     * @param message mensaje MQTT recibido.
     */
    private void handleMessage(String topic, MqttMessage message) {
        try {
            String json = new String(message.getPayload(), StandardCharsets.UTF_8);
            ReadingRequestDto dto = objectMapper.readValue(json, ReadingRequestDto.class);
            readingService.ingest(dto);
        } catch (Exception e) {
            log.warn("Message on {} rejected: {}", topic, e.getMessage());
        }
    }

    /**
     * Callback invocado por cada mensaje del topic de estado. Lee el estado
     * (online/offline) y se lo pasa al {@link DeviceStatusService}. Si falla, el
     * mensaje se descarta con un aviso en el log.
     *
     * @param topic   topic del que llega el mensaje.
     * @param message mensaje MQTT recibido.
     */
    private void handleStatus(String topic,MqttMessage message){
        try {
            String status = new String(message.getPayload(),StandardCharsets.UTF_8);
            deviceStatusService.updateStatus(status);
            log.info("Device status received: {}", status);
        } catch (Exception e) {
            log.warn("Status message on {} rejected: {}", topic, e.getMessage());
        }
    }

    /**
     * Publica una orden de escenario en el topic de la demostración para que el
     * simulador la adopte. Si la publicación falla, se registra en el log sin
     * interrumpir el flujo.
     *
     * @param scenario clave del escenario a activar.
     */
    public void publishScenario(String scenario) {
        try {
            MqttMessage message = new MqttMessage(scenario.getBytes(StandardCharsets.UTF_8));
            message.setQos(1);
            client.publish(SCENARIO_TOPIC, message);
            log.info("Scenario command published: {}", scenario);
        } catch (MqttException e) {
            log.error("Could not publish scenario {}: {}", scenario, e.getMessage());
        }
    }

        /**
     * Cierra la conexión con el broker de forma limpia cuando el
     * contexto de Spring se destruye.
     */
    @PreDestroy
    public void disconnect() {
        try {

            if (client != null && client.isConnected()) {
                client.disconnect();
                client.close();
            }
        } catch (MqttException e) {
            log.warn("Error disconnecting from MQTT broker: {}", e.getMessage());
        }
    }

}
