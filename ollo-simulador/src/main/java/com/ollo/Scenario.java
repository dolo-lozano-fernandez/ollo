package com.ollo;

public enum Scenario {
    NORMAL(73.5, 3.0, 15.0),
    LOW_TEMPERATURE(71.5, 3.0, 15.0),
    HIGH_FLOW(73.0, 3.0, 27.0),
    HIGH_PRESSURE(74.8, 4.5, 24.0),
    SENSOR_FAULT(-127,3,15);

    private final double temperature;
    private final double pressure;
    private final double flow;

    Scenario(double temperature, double pressure, double flow) {
        this.temperature = temperature;
        this.pressure = pressure;
        this.flow = flow;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getPressure() {
        return pressure;
    }

    public double getFlow() {
        return flow;
    }
}
