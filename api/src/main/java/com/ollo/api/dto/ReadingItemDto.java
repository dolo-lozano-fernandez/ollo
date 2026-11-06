package com.ollo.api.dto;



/** Una lectura individual dentro de un mensaje de telemetría (tag, valor, unidad). */
public class ReadingItemDto {
 private String tag;
 private double value;
 private String unit;

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
