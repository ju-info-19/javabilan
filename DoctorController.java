package com.clinic.controller;

import com.clinic.entity.Doctor;
import com.clinic.service.DoctorService;
import com.clinic.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    
    @Autowired
    private DoctorService doctorService;
    
    @Autowired
    private TokenService tokenService;
    
    // Expose un point de terminaison GET pour la disponibilité du médecin
    @GetMapping("/{id}/availability")
    public ResponseEntity<Map<String, Object>> getDoctorAvailability(
            @PathVariable Long id,
            @RequestParam String date,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        
        Map<String, Object> response = new HashMap<>();
        
        // Valide le token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.put("success", false);
            response.put("message", "Token d'authentification manquant ou invalide");
            return ResponseEntity.status(401).body(response);
        }
        
        String token = authHeader.substring(7);
        if (!tokenService.validateToken(token)) {
            response.put("success", false);
            response.put("message", "Token invalide ou expiré");
            return ResponseEntity.status(401).body(response);
        }
        
        // Retourne une réponse structurée
        List<String> availableSlots = doctorService.getAvailableTimeSlots(id, date);
        response.put("success", true);
        response.put("doctorId", id);
        response.put("date", date);
        response.put("availableSlots", availableSlots);
        response.put("count", availableSlots.size());
        
        return ResponseEntity.ok(response);
    }
    
    // GET tous les médecins
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }
    
    // GET médecins par spécialité
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<Doctor>> getDoctorsBySpecialization(@PathVariable String specialization) {
        return ResponseEntity.ok(doctorService.getDoctorsBySpecialization(specialization));
    }
}