package com.clinic.service;

import com.clinic.entity.Doctor;
import com.clinic.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.*;

@Service
public class DoctorService {
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    @Autowired
    private TokenService tokenService;
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    // Retourne les créneaux horaires disponibles pour le médecin à une date donnée
    public List<String> getAvailableTimeSlots(Long doctorId, String date) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        if (doctorOpt.isEmpty()) {
            return new ArrayList<>();
        }
        
        Doctor doctor = doctorOpt.get();
        String availableTimes = doctor.getAvailableTimes();
        
        if (availableTimes == null || availableTimes.isEmpty()) {
            return new ArrayList<>();
        }
        
        try {
            JsonNode jsonNode = objectMapper.readTree(availableTimes);
            List<String> slots = new ArrayList<>();
            if (jsonNode.has(date)) {
                jsonNode.get(date).forEach(slot -> slots.add(slot.asText()));
            }
            return slots;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
    
    // Valide les identifiants de connexion du médecin et retourne une réponse structurée
    public Map<String, Object> validateDoctorLogin(String email, String password) {
        Map<String, Object> response = new HashMap<>();
        
        Optional<Doctor> doctorOpt = doctorRepository.findByEmail(email);
        
        if (doctorOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "Médecin non trouvé");
            return response;
        }
        
        Doctor doctor = doctorOpt.get();
        
        if (doctor.getPassword().equals(password)) {
            String token = tokenService.generateToken(email, "DOCTOR");
            response.put("success", true);
            response.put("message", "Connexion réussie");
            response.put("token", token);
            response.put("doctorId", doctor.getId());
            response.put("doctorName", doctor.getFirstName() + " " + doctor.getLastName());
        } else {
            response.put("success", false);
            response.put("message", "Mot de passe incorrect");
        }
        
        return response;
    }
    
    // Récupère tous les médecins
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
    
    // Récupère les médecins par spécialité
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }
}