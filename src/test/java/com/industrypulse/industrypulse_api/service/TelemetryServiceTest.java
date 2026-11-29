package com.industrypulse.industrypulse_api.service;

import com.industrypulse.industrypulse_api.dto.CreateTelemetryRequest;
import com.industrypulse.industrypulse_api.dto.TelemetryResponse;
import com.industrypulse.industrypulse_api.exception.ResourceNotFoundException;
import com.industrypulse.industrypulse_api.model.Machine;
import com.industrypulse.industrypulse_api.model.MachineStatus;
import com.industrypulse.industrypulse_api.model.Telemetry;
import com.industrypulse.industrypulse_api.repository.MachineRepository;
import com.industrypulse.industrypulse_api.repository.TelemetryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TelemetryServiceTest {

    @Mock
    private TelemetryRepository telemetryRepository;

    @Mock
    private MachineRepository machineRepository;

    @InjectMocks
    private TelemetryService telemetryService;

    @Test
    void shouldTriggerAlertAndSetMachineToWarning_whenTemperatureExceedsThreshold() {
        // GIVEN (Préparation des données et des mocks)
        Machine machine = new Machine("MULTIVAC-01", "Operculeuse", "Atelier A");
        CreateTelemetryRequest request = new CreateTelemetryRequest("MULTIVAC-01", 85.0, 30.0);

        when(machineRepository.findByCode("MULTIVAC-01")).thenReturn(Optional.of(machine));
        when(telemetryRepository.save(any(Telemetry.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // WHEN (Exécution de la méthode métier)
        TelemetryResponse response = telemetryService.recordTelemetry(request);

        // THEN (Vérification des assertions)
        assertTrue(response.alert());
        assertEquals(MachineStatus.WARNING, machine.getStatus());
        verify(machineRepository, times(1)).save(machine);
        verify(telemetryRepository, times(1)).save(any(Telemetry.class));
    }

    @Test
    void shouldThrowResourceNotFoundException_whenMachineDoesNotExist() {
        // GIVEN
        CreateTelemetryRequest request = new CreateTelemetryRequest("INCONNUE-99", 25.0, 20.0);
        when(machineRepository.findByCode("INCONNUE-99")).thenReturn(Optional.empty());

        // WHEN & THEN
        assertThrows(ResourceNotFoundException.class, () -> telemetryService.recordTelemetry(request));
        verify(telemetryRepository, never()).save(any());
    }
}
