package com.ollo;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Random;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;

/**
 * Simulador del dispositivo ESP32: publica por MQTT las lecturas de TT-101,
 * PT-101 y FT-101 cada segundo, con pequeñas variaciones aleatorias en torno a
 * un punto de funcionamiento normal (73,5 °C, 3 bar y 12,6 L/min). Sustituye al
 * hardware mientras no está disponible y sirve para forzar escenarios en la
 * demo cambiando los valores base del punto de funcionamiento.
 */
public class Simulator {

    private static final String BROKER_URL = "tcp://localhost:1883";
    private static final String CLIENT_ID = "ollo-sim-esp32-htst-01";
    private static final String DEVICE = "esp32-htst-01";
    private static final String TOPIC = "ollo/" + DEVICE + "/readings";

    private static final String SCENARIO_TOPIC = "ollo/sim/scenario";
    private static volatile Scenario currentScenario = Scenario.NORMAL;

    private static final String STATUS_TOPIC = "ollo/sim/status";

    private static final Random RANDOM = new Random();


    private static final String JSON_TEMPLATE = """
        {
          "device": "%s",
          "timestamp": "%s",
          "readings": [
            { "tag": "TT-101", "value": %.2f, "unit": "°C" },
            { "tag": "PT-101", "value": %.2f, "unit": "bar" },
            { "tag": "FT-101", "value": %.2f, "unit": "L/min" }
          ]
        }
        """;

    /**
     * Punto de entrada del simulador. Conecta con el broker, registra un
     * shutdown hook para cerrar el cliente al terminar, y entra en un bucle
     * infinito que publica una lectura cada segundo con QoS 1.
     */
    public static void main(String[] args) throws Exception {
        MqttClient client = new MqttClient(BROKER_URL, CLIENT_ID, new MemoryPersistence());
        MqttConnectOptions options = new MqttConnectOptions();
        options.setAutomaticReconnect(true);
        options.setCleanSession(true);
        options.setWill(STATUS_TOPIC,"offline".getBytes(StandardCharsets.UTF_8),1,true);
        client.connect(options);
        client.publish(STATUS_TOPIC,"online".getBytes(StandardCharsets.UTF_8),1,true);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                if (client.isConnected()) {
                    client.publish(STATUS_TOPIC,"offline".getBytes(StandardCharsets.UTF_8),1,true);
                    client.disconnect();
                }
                client.close();
                System.out.println("MQTT client close cleanly");
            } catch (MqttException e) {
                System.err.println("Error closing MQTT client: " + e.getMessage());
            }
        }));

            client.subscribe(SCENARIO_TOPIC,(topic, message) -> {
                String name = new String(message.getPayload()).trim();
                try {
                currentScenario = Scenario.valueOf(name);
                System.out.println("Escenario cambiado " + name);
                }catch (IllegalArgumentException e){
                    System.err.println("Escenario desconocido: " + name);
                }

            });

        while (true) {

            double tt = vary(currentScenario.getTemperature(), 0.1);
            double pt = vary(currentScenario.getPressure(), 0.02);
            double ft = vary(currentScenario.getFlow(), 0.1);

            String timestamp = Instant.now().truncatedTo(ChronoUnit.MILLIS).toString();
            String json = String.format(Locale.ROOT, JSON_TEMPLATE, DEVICE, timestamp, tt, pt, ft);

            MqttMessage message = new MqttMessage(json.getBytes(StandardCharsets.UTF_8));
            message.setQos(1);
            client.publish(TOPIC, message);
            System.out.println("Simulator connected to " + BROKER_URL + ", publishing on " + TOPIC);
            System.out.println(json);
            Thread.sleep(1000);

        }
    }

    /**
     * Devuelve un valor cercano al punto de funcionamiento con una variación
     * aleatoria uniforme. Simula el ruido natural de un sensor sin provocar
     * cruces de límite.
     *
     * @param normal valor central (punto de funcionamiento).
     * @param maxVariation amplitud máxima de la desviación.
     * @return un número entre {@code normal - maxVariation} y
     * {@code normal + maxVariation}.
     */
    private static double vary(double normal, double maxVariation) {
        return normal + (RANDOM.nextDouble() * 2 - 1) * maxVariation;
    }
}
