package com.industrypulse.industrypulse_api.dto;

import com.industrypulse.industrypulse_api.model.MachineStatus;
import java.time.LocalDateTime;

public record MachineResponse(
        Long id,
        String code,
        String name,
        String location,
        MachineStatus status,
        LocalDateTime createdAt
) {}
