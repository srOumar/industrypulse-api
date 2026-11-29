package com.industrypulse.industrypulse_api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "telemetries")
public class Telemetry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double temperature;

    @Column(nullable = false)
    private Double pressure;

    @Column(nullable = false)
    private boolean alert = false;

    @Column(name = "recorded_at", nullable = false, updatable = false)
    private LocalDateTime recordedAt;

    // Relation Many-to-One optimisée en mode LAZY
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "machine_id", nullable = false)
    private Machine machine;

    @PrePersist
    protected void onRecord() {
        this.recordedAt = LocalDateTime.now();
    }

    public Telemetry() {}

    public Telemetry(Double temperature, Double pressure, boolean alert, Machine machine) {
        this.temperature = temperature;
        this.pressure = pressure;
        this.alert = alert;
        this.machine = machine;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public Double getPressure() { return pressure; }
    public void setPressure(Double pressure) { this.pressure = pressure; }
    public boolean isAlert() { return alert; }
    public void setAlert(boolean alert) { this.alert = alert; }
    public LocalDateTime getRecordedAt() { return recordedAt; }
    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }
}
