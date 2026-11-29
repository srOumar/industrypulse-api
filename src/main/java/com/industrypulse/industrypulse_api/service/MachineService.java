package com.industrypulse.industrypulse_api.service;

import com.industrypulse.industrypulse_api.dto.CreateMachineRequest;
import com.industrypulse.industrypulse_api.dto.MachineResponse;
import com.industrypulse.industrypulse_api.exception.DuplicateResourceException;
import com.industrypulse.industrypulse_api.exception.ResourceNotFoundException;
import com.industrypulse.industrypulse_api.model.Machine;
import com.industrypulse.industrypulse_api.repository.MachineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MachineService {

    private final MachineRepository machineRepository;

    // Injection par constructeur (Bonne pratique Craft)
    public MachineService(MachineRepository machineRepository) {
        this.machineRepository = machineRepository;
    }

    @Transactional
    public MachineResponse createMachine(CreateMachineRequest request) {
        if (machineRepository.existsByCode(request.code())) {
            throw new DuplicateResourceException("Une machine avec le code '" + request.code() + "' existe déjà.");
        }

        Machine machine = new Machine(request.code(), request.name(), request.location());
        Machine saved = machineRepository.save(machine);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<MachineResponse> getAllMachines() {
        return machineRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public MachineResponse getMachineByCode(String code) {
        Machine machine = machineRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Machine introuvable avec le code : " + code));
        return toResponse(machine);
    }

    private MachineResponse toResponse(Machine machine) {
        return new MachineResponse(
                machine.getId(),
                machine.getCode(),
                machine.getName(),
                machine.getLocation(),
                machine.getStatus(),
                machine.getCreatedAt()
        );
    }
}
