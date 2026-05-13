# 🗄️ MySQL Database Schema - Smart Clinic Management System

## Tables Definition

### Table 1: doctor
| Field | Type | Constraint | Description |
|-------|------|------------|-------------|
| id | BIGINT | PRIMARY KEY AUTO_INCREMENT | Unique identifier |
| email | VARCHAR(100) | UNIQUE NOT NULL | Doctor email |
| password | VARCHAR(255) | NOT NULL | Encrypted password |
| first_name | VARCHAR(50) | NOT NULL | First name |
| last_name | VARCHAR(50) | NOT NULL | Last name |
| specialization | VARCHAR(100) | NOT NULL | Medical specialty |
| phone | VARCHAR(20) | - | Phone number |
| available_times | JSON | - | Availability slots |

### Table 2: patient
| Field | Type | Constraint | Description |
|-------|------|------------|-------------|
| id | BIGINT | PRIMARY KEY AUTO_INCREMENT | Unique identifier |
| email | VARCHAR(100) | UNIQUE NOT NULL | Patient email |
| password | VARCHAR(255) | NOT NULL | Encrypted password |
| first_name | VARCHAR(50) | NOT NULL | First name |
| last_name | VARCHAR(50) | NOT NULL | Last name |
| phone | VARCHAR(20) | NOT NULL | Phone number |
| date_of_birth | DATE | - | Birth date |
| address | TEXT | - | Postal address |

### Table 3: appointment
| Field | Type | Constraint | Description |
|-------|------|------------|-------------|
| id | BIGINT | PRIMARY KEY AUTO_INCREMENT | Unique identifier |
| doctor_id | BIGINT | FOREIGN KEY → doctor(id) | Doctor reference |
| patient_id | BIGINT | FOREIGN KEY → patient(id) | Patient reference |
| appointment_time | DATETIME | NOT NULL | Appointment date/time |
| status | VARCHAR(20) | DEFAULT 'SCHEDULED' | Status |
| reason | TEXT | - | Consultation reason |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Creation date |

### Table 4: prescription
| Field | Type | Constraint | Description |
|-------|------|------------|-------------|
| id | BIGINT | PRIMARY KEY AUTO_INCREMENT | Unique identifier |
| patient_id | BIGINT | FOREIGN KEY → patient(id) | Patient reference |
| doctor_id | BIGINT | FOREIGN KEY → doctor(id) | Doctor reference |
| medication | VARCHAR(200) | NOT NULL | Medication name |
| dosage | VARCHAR(100) | - | Dosage |
| instructions | TEXT | - | Usage instructions |
| prescribed_date | DATE | - | Prescription date |

## Foreign Keys
```sql
ALTER TABLE appointment ADD CONSTRAINT fk_appointment_doctor 
FOREIGN KEY (doctor_id) REFERENCES doctor(id);
ALTER TABLE appointment ADD CONSTRAINT fk_appointment_patient 
FOREIGN KEY (patient_id) REFERENCES patient(id);
ALTER TABLE prescription ADD CONSTRAINT fk_prescription_patient 
FOREIGN KEY (patient_id) REFERENCES patient(id);
ALTER TABLE prescription ADD CONSTRAINT fk_prescription_doctor 
FOREIGN KEY (doctor_id) REFERENCES doctor(id);
