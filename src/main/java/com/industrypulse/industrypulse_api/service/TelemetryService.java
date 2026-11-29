package com.industrypulse.industrypulse_api.service;

import com.industrypulse.industrypulse_api.dto.CreateTelemetryRequest;
import com.industrypulse.industrypulse_api.dto.TelemetryResponse;
import com.industrypulse.industrypulse_api.exception.ResourceNotFoundException;
import com.industrypulse.industrypulse_api.model.Machine;
import com.industrypulse.industrypulse_api.model.MachineStatus;
import com.industrypulse.industrypulse_api.model.Telemetry;
import com.industrypulse.industrypulse_api.repository.MachineRepository;
import com.industrypulse.industrypulse_api.repository.TelemetryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TelemetryService {

    public static final double MAX_TEMP_THRESHOLD = 80.0;
    public static final double MAX_PRESSURE_THRESHOLD = 100.0;

    private final TelemetryRepository telemetryRepository;
    private final MachineRepository machineRepository;

    public TelemetryService(TelemetryRepository telemetryRepository, MachineRepository machineRepository) {
        this.telemetryRepository = telemetryRepository;
        this.machineRepository = machineRepository;
    }

    @Transactional
    public TelemetryResponse recordTelemetry(CreateTelemetryRequest request) {
        Machine machine = machineRepository.findByCode(request.machineCode())
                .orElseThrow(() -> new ResourceNotFoundException("Machine introuvable : " + request.machineCode()));

        // Règle métier : Détection d'anomalie
        boolean isAlert = request.temperature() > MAX_TEMP_THRESHOLD || request.pressure() > MAX_PRESSURE_THRESHOLD;

        // Mise à jour de l'état de la machine en conséquence
        machine.setStatus(isAlert ? MachineStatus.WARNING : MachineStatus.RUNNING);
        machineRepository.save(machine);

        Telemetry telemetry = new Telemetry(request.temperature(), request.pressure(), isAlert, machine);
        Telemetry saved = telemetryRepository.save(telemetry);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<TelemetryResponse> getRecentTelemetries(String machineCode) {
        Machine machine = machineRepository.findByCode(machineCode)
                .orElseThrow(() -> new ResourceNotFoundException("Machine introuvable : " + machineCode));

        return telemetryRepository.findTop10ByMachineIdOrderByRecordedAtDesc(machine.getId()).stream()
                .map(this::toResponse)
                .toList();
    }

    private TelemetryResponse toResponse(Telemetry telemetry) {
        return new TelemetryResponse(
                telemetry.getId(),
                telemetry.getMachine().getCode(),
                telemetry.getTemperature(),
                telemetry.getPressure(),
                telemetry.isAlert(),
                telemetry.getRecordedAt()
        );
    }
}
