package com.clinic.controller;

import com.clinic.entity.Prescription;
import com.clinic.service.PrescriptionService;
import com.clinic.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {
    
    @Autowired
    private PrescriptionService prescriptionService;
    
    @Autowired
    private TokenService tokenService;
    
    // Point de terminaison POST enregistre une prescription avec validation
    @PostMapping
    public ResponseEntity<Map<String, Object>> createPrescription(
            @Valid @RequestBody PrescriptionRequest request,
            @RequestHeader("Authorization") String authHeader) {
        
        Map<String, Object> response = new HashMap<>();
        
        // Validation du token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.put("success", false);
            response.put("message", "Token d'authentification requis");
            return ResponseEntity.status(401).body(response);
        }
        
        String token = authHeader.substring(7);
        if (!tokenService.validateToken(token)) {
            response.put("success", false);
            response.put("message", "Token invalide");
            return ResponseEntity.status(401).body(response);
        }
        
        try {
            Prescription prescription = prescriptionService.createPrescription(
                request.getPatientId(),
                request.getDoctorId(),
                request.getMedication(),
                request.getDosage(),
                request.getInstructions()
            );
            
            response.put("success", true);
            response.put("message", "Prescription enregistrée avec succès");
            response.put("prescriptionId", prescription.getId());
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Erreur: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // GET prescriptions par patient
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Prescription>> getPrescriptionsByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionsByPatient(patientId));
    }
}

class PrescriptionRequest {
    private Long patientId;
    private Long doctorId;
    private String medication;
    private String dosage;
    private String instructions;
    
    // Getters et Setters
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public String getMedication() { return medication; }
    public void setMedication(String medication) { this.medication = medication; }
    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
}