package com.clinic.repository;

import com.clinic.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    
    // Récupère le patient par email - requête dérivée
    Optional<Patient> findByEmail(String email);
    
    // Récupère le patient par email ou par téléphone
    Optional<Patient> findByEmailOrPhone(String email, String phone);
    
    // Vérifie si un patient existe par email
    boolean existsByEmail(String email);
    
    // Requête personnalisée
    @Query("SELECT p FROM Patient p WHERE p.email = :email OR p.phone = :phone")
    Optional<Patient> findPatientByEmailOrPhone(@Param("email") String email, @Param("phone") String phone);
}