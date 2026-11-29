package com.industrypulse.industrypulse_api.dto;

import java.time.LocalDateTime;

public record TelemetryResponse(
        Long id,
        String machineCode,
        Double temperature,
        Double pressure,
        boolean alert,
        LocalDateTime recordedAt
) {}
