package com.ollo.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TelemetryReading(@NotBlank String tag,
                               @NotNull BigDecimal value,
                               String unit) {
}
