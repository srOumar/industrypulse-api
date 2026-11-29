package com.industrypulse.industrypulse_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateMachineRequest(
        @NotBlank(message = "Le code machine est obligatoire")
        @Size(max = 50, message = "Le code ne doit pas dépasser 50 caractères")
        String code,

        @NotBlank(message = "Le nom de la machine est obligatoire")
        @Size(max = 100)
        String name,

        @NotBlank(message = "La localisation est obligatoire")
        @Size(max = 100)
        String location
) {}
