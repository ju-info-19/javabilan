package com.clinic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "patient")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    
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
    @Pattern(regexp = "^[0-9+]{8,15}$", message = "Téléphone invalide")
    private String phone;
    
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    
    @Column(length = 500)
    private String address;
    
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Appointment> appointments;
    
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Prescription> prescriptions;
}