package com.clinic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "doctor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    @Email(message = "Email doit être valide")
    @NotBlank(message = "Email est obligatoire")
    private String email;
    
    @Column(nullable = false)
    @NotBlank(message = "Mot de passe est obligatoire")
    @JsonIgnore
    private String password;
    
    @Column(name = "first_name", nullable = false)
    @NotBlank(message = "Prénom est obligatoire")
    private String firstName;
    
    @Column(name = "last_name", nullable = false)
    @NotBlank(message = "Nom est obligatoire")
    private String lastName;
    
    @Column(nullable = false)
    @NotBlank(message = "Spécialisation est obligatoire")
    private String specialization;
    
    @Column
    @Pattern(regexp = "^[0-9+]{8,15}$", message = "Téléphone invalide")
    private String phone;
    
    @Column(name = "available_times", columnDefinition = "JSON")
    private String availableTimes;
    
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Appointment> appointments;
    
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Prescription> prescriptions;
}