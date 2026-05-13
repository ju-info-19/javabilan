package com.clinic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    @NotNull(message = "Médecin est obligatoire")
    private Doctor doctor;
    
    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    @NotNull(message = "Patient est obligatoire")
    private Patient patient;
    
    @Column(name = "appointment_time", nullable = false)
    @NotNull(message = "Date et heure du rendez-vous sont obligatoires")
    @Future(message = "Le rendez-vous doit être dans le futur")
    private LocalDateTime appointmentTime;
    
    @Column(nullable = false)
    @NotBlank(message = "Statut est obligatoire")
    private String status = "SCHEDULED";
    
    @Column(length = 500)
    private String reason;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) status = "SCHEDULED";
    }
}