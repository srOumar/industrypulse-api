package com.industrypulse.industrypulse_api.controller;

import com.industrypulse.industrypulse_api.dto.CreateTelemetryRequest;
import com.industrypulse.industrypulse_api.dto.TelemetryResponse;
import com.industrypulse.industrypulse_api.service.TelemetryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/telemetries")
public class TelemetryController {

    private final TelemetryService telemetryService;

    public TelemetryController(TelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }

    @PostMapping
    public ResponseEntity<TelemetryResponse> recordTelemetry(@Valid @RequestBody CreateTelemetryRequest request) {
        TelemetryResponse saved = telemetryService.recordTelemetry(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/machine/{code}")
    public ResponseEntity<List<TelemetryResponse>> getRecentTelemetries(@PathVariable String code) {
        return ResponseEntity.ok(telemetryService.getRecentTelemetries(code));
    }
}
