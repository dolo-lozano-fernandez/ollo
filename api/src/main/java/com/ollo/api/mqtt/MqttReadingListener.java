package com.ollo.api.mqtt;

import com.ollo.api.service.ReadingService;
import com.ollo.api.service.ReadingServiceImpl;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class MqttReadingListener {
    private final ReadingService readingService;
    private MqttClient client;
    private final String brokerUrl;
    private final String clientId;
    private final String topic;
    private final ObjectMapper objectMapper;
    private static final Logger log = LoggerFactory.getLogger(MqttReadingListener.class);


    public MqttReadingListener(ReadingService readingService,
                               ObjectMapper objectMapper,
                               @Value("${ollo.mqtt.broker-url}") String brokerUrl,
                               @Value("${ollo.mqtt.client-id}") String clientId,
                               @Value("${ollo.mqtt.topic}") String topic) {
        this.readingService = readingService;
        this.brokerUrl = brokerUrl;
        this.clientId = clientId;
        this.topic = topic;
        this.objectMapper = objectMapper;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void connect(){
        try {

            client = new MqttClient(brokerUrl,clientId,new MemoryPersistence());
            MqttConnectOptions options =  new MqttConnectOptions();
            options.setAutomaticReconnect(true);
            options.setCleanSession(false);

            client.connect(options);

            client.subscribe(topic,1, this::handleMessage);

            log.info("Connected to MQTT broker {} and subscribed to {}", brokerUrl, topic);

        }catch (MqttException e){
            log.error("Could not connect to MQTT broker {}: {}", brokerUrl, e.getMessage());
        }
    }
}
