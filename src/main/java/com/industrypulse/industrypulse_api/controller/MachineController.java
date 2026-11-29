package com.industrypulse.industrypulse_api.controller;

import com.industrypulse.industrypulse_api.dto.CreateMachineRequest;
import com.industrypulse.industrypulse_api.dto.MachineResponse;
import com.industrypulse.industrypulse_api.service.MachineService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/machines")
public class MachineController {

    private final MachineService machineService;

    public MachineController(MachineService machineService) {
        this.machineService = machineService;
    }

    @PostMapping
    public ResponseEntity<MachineResponse> createMachine(@Valid @RequestBody CreateMachineRequest request) {
        MachineResponse created = machineService.createMachine(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<MachineResponse>> getAllMachines() {
        return ResponseEntity.ok(machineService.getAllMachines());
    }

    @GetMapping("/{code}")
    public ResponseEntity<MachineResponse> getMachineByCode(@PathVariable String code) {
        return ResponseEntity.ok(machineService.getMachineByCode(code));
    }
}
