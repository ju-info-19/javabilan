CREATE INDEX idx_doctor_specialization ON doctor(specialization);
CREATE INDEX idx_patient_email ON patient(email);
CREATE INDEX idx_appointment_doctor_date ON appointment(doctor_id, appointment_time);
CREATE INDEX idx_appointment_patient_status ON appointment(patient_id, status);
CREATE INDEX idx_appointment_date ON appointment(appointment_time);