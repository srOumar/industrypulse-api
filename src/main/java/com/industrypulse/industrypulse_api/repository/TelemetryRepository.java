package com.industrypulse.industrypulse_api.repository;

import com.industrypulse.industrypulse_api.model.Telemetry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TelemetryRepository extends JpaRepository<Telemetry, Long> {

    // Récupère les 10 derniers relevés d'une machine triés du plus récent au plus ancien
    List<Telemetry> findTop10ByMachineIdOrderByRecordedAtDesc(Long machineId);

}
