package com.industrypulse.industrypulse_api.repository;

import com.industrypulse.industrypulse_api.model.Machine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MachineRepository extends JpaRepository<Machine, Long> {

    // Spring Data génère automatiquement : SELECT * FROM machines WHERE code = ?
    Optional<Machine> findByCode(String code);
    boolean existsByCode(String code);
}
