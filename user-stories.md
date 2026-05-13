# 📋 User Stories - Smart Clinic Management System

## 👨‍⚕️ Médecin (Doctor)

| ID | En tant que... | Je veux... | Afin de... |
|----|---------------|------------|-------------|
| US-D01 | Médecin | me connecter avec mon email et mot de passe | accéder à mon espace sécurisé |
| US-D02 | Médecin | consulter mon agenda quotidien | voir mes rendez-vous programmés |
| US-D03 | Médecin | voir la liste de mes patients | accéder à leurs dossiers médicaux |
| US-D04 | Médecin | prescrire des médicaments à un patient | assurer le suivi du traitement |
| US-D05 | Médecin | consulter l'historique des prescriptions d'un patient | éviter les interactions médicamenteuses |
| US-D06 | Médecin | définir mes disponibilités par créneaux horaires | permettre aux patients de prendre RDV |
| US-D07 | Médecin | modifier/annuler un rendez-vous | gérer les changements d'agenda |
| US-D08 | Médecin | ajouter des notes médicales après consultation | documenter le suivi patient |

## 🏥 Patient (Patient)

| ID | En tant que... | Je veux... | Afin de... |
|----|---------------|------------|-------------|
| US-P01 | Patient | créer un compte avec mes informations | m'inscrire sur la plateforme |
| US-P02 | Patient | me connecter avec mes identifiants | accéder à mon espace personnel |
| US-P03 | Patient | rechercher un médecin par spécialité | trouver le spécialiste approprié |
| US-P04 | Patient | consulter les disponibilités d'un médecin | choisir un créneau horaire libre |
| US-P05 | Patient | prendre rendez-vous en ligne | planifier ma consultation médicale |
| US-P06 | Patient | voir mes rendez-vous passés et futurs | suivre mes consultations |
| US-P07 | Patient | annuler un rendez-vous avant 24h | libérer le créneau pour d'autres |
| US-P08 | Patient | consulter mes prescriptions | suivre mes traitements |

## 👑 Administrateur (Admin)

| ID | En tant que... | Je veux... | Afin de... |
|----|---------------|------------|-------------|
| US-A01 | Administrateur | me connecter au portail admin | gérer le système |
| US-A02 | Administrateur | ajouter un nouveau médecin | élargir l'équipe médicale |
| US-A03 | Administrateur | modifier/supprimer un médecin | mettre à jour les informations |
| US-A04 | Administrateur | visualiser tous les rendez-vous | superviser l'activité |
| US-A05 | Administrateur | générer des rapports statistiques | analyser les performances |
| US-A06 | Administrateur | gérer les comptes patients | maintenir la base de données |
| US-A07 | Administrateur | configurer les paramètres système | personnaliser l'application |

## ✅ Critères d'acceptation communs

- Authentification sécurisée (JWT)
- Interface responsive (mobile/desktop)
- Notifications en temps réel
- Validation des données côté serveur