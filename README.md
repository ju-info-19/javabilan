# 🏥 Smart Clinic Management System

## Description
Système de Gestion de Clinique Intelligente - Une application complète pour la gestion des cliniques médicales avec microservices, API REST, et interfaces utilisateur.

## Technologies Utilisées
- **Backend**: Java 17, Spring Boot 3.x, Spring Data JPA, Spring Security
- **Base de données**: MySQL, MongoDB (NoSQL pour logs)
- **Frontend**: HTML5, CSS3, JavaScript, TailwindCSS
- **Containerisation**: Docker, Docker Compose
- **CI/CD**: GitHub Actions
- **API Documentation**: Swagger/OpenAPI 3.0

## Structure du Projet

### Microservices
1. **User Service** - Gestion des utilisateurs (médecins, patients, admins)
2. **Appointment Service** - Gestion des rendez-vous
3. **Medical Record Service** - Dossiers médicaux
4. **Billing Service** - Facturation
5. **Notification Service** - Notifications email/SMS

## Installation

### Prérequis
- Java 17+
- Maven 3.8+
- MySQL 8.0+
- Docker 20.10+
- Git

### Installation Locale

```bash
# Cloner le dépôt
git clone https://github.com/votre-username/smart-clinic-management.git
cd smart-clinic-management

# Compiler le backend
cd backend
mvn clean install

# Démarrer avec Docker
docker-compose up -d

# Accéder à l'application
# Frontend: http://localhost:8080
# API: http://localhost:8080/api