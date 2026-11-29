package com.industrypulse.industrypulse_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateTelemetryRequest(
        @NotBlank(message = "Le code machine est obligatoire")
        String machineCode,

        @NotNull(message = "La température est obligatoire")
        Double temperature,

        @NotNull(message = "La pression est obligatoire")
        @PositiveOrZero(message = "La pression ne peut pas être négative")
        Double pressure
) {}
