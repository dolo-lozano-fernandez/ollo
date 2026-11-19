package com.ollo.api.controller;

import com.ollo.api.mqtt.MqttGateway;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * Controlador REST de la demostración.
 *
 * Expone el endpoint bajo {@code /api/demo} para lanzar los escenarios de
 * simulación, reservado a administradores.
 */
@RestController
@RequestMapping("/api/demo")
public class DemoController {

  private final MqttGateway  mqttGateway;

    public DemoController(MqttGateway mqttGateway) {
        this.mqttGateway = mqttGateway;
    }

    /**
     * Lanza un escenario de simulación, publicándolo por MQTT para que el simulador lo adopte.
     *
     * @param scenario clave del escenario a activar.
     */
    @PostMapping("/scenario/{scenario}")
    public void postScenario(@PathVariable String scenario){
        mqttGateway.publishScenario(scenario);
    }
}
