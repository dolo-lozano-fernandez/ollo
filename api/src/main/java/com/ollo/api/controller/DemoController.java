package com.ollo.api.controller;

import com.ollo.api.mqtt.MqttGateway;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

  private final MqttGateway  mqttGateway;

    public DemoController(MqttGateway mqttGateway) {
        this.mqttGateway = mqttGateway;
    }

    @PostMapping("/scenario/{scenario}")
    public void postScenario(@PathVariable String scenario){
        mqttGateway.publishScenario(scenario);
    }
}
