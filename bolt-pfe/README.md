# Bolt — Projet de Fin d'Études : gestion d'une division administrative

Application web de gestion administrative d'une division : organigramme (divisions, services, employés), dossiers et documents, comités et activités, avec un tableau de bord statistique. Réalisée pour un organisme public dans le cadre du PFE.

| | |
|---|---|
| **Contexte** | Projet de fin d'études — 5A (2024-25) |
| **Période** | 2025 |
| **Backend** | Java 21, Spring Boot 3.4.4, Spring Web, Spring Data JPA, Spring Data REST, Spring Security + JWT (jjwt 0.11.5), Lombok, MySQL |
| **Frontend** | Angular 18 |

> **Le code source n'est pas publié.** Le projet a été réalisé pour un organisme et son code lui appartient : ce dépôt ne contient que cette fiche et des captures d'écran (`screenshots/`, données fictives).

## Fonctionnalités

- **Authentification** par login et jeton **JWT** ; les routes de l'API sont protégées par un filtre de sécurité, avec gestion des rôles.
- **Organisation** : organismes, divisions, services et employés (CIN, spécialité, date d'embauche, coordonnées, photo, rôle).
- **Dossiers** : création et suivi (numéro, intitulé, description, statut, responsable, service), avec leurs **documents** (type, document final ou non, fichier PDF stocké sur le serveur, téléchargement).
- **Comités et activités** : planification des comités (échelle, titre, date, secrétariat, arrêté PDF) et de leurs activités (objet, type, organisme, lieu, date, durée, résumé, pièces jointes).
- **Tableau de bord** : totaux (dossiers, documents, comités, employés, activités), répartition des dossiers par statut, cinq derniers dossiers, derniers documents, activité mensuelle dossiers/documents, activités à venir.
- **Gestion des fichiers** : envoi multipart (10 Mo maximum) et lecture des pièces jointes.

## Modèle de données

| Entité | Relations |
|---|---|
| `Division` | possède des `Service` |
| `Service` | appartient à une `Division` ; a des `Employee`, `Dossier` et `Activite` |
| `Employee` | appartient à un `Service` |
| `Dossier` | appartient à un `Service` ; contient des `Document` (cascade) |
| `Document` | appartient à un `Dossier` |
| `Comite` | regroupe des `Activite` |
| `Activite` | liée à un `Service` et à un `Comite` |
| `Organisation`, `Utilisateur` | référentiel organismes ; comptes applicatifs |

## API REST

Contrôleurs exposés sous un préfixe commun : `activites`, `comites`, `dashboard`, `divisions`, `documents`, `dossiers`, `employees`, `files`, `organisations`, `services`, plus `POST /login`. Chaque ressource propose les opérations CRUD classiques (`GET`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`), et quelques routes spécifiques : `/dashboard/statistics`, `/dashboard/dossier-status-counts`, `/dashboard/upcoming-activities`, téléchargement du fichier d'un document ou de l'arrêté d'un comité.

## Architecture backend

```
configuration/   sécurité (Spring Security, CORS)
filters/         filtre JWT sur chaque requête
utils/           génération et validation des jetons
dao/             repositories Spring Data JPA
entities/        modèle JPA
dto/             objets de transfert (login, dashboard, documents…)
metier/          services (logique métier, stockage de fichiers)
web/             contrôleurs REST
exception/       gestionnaire global d'erreurs
```

## Lancer le projet (en local)

1. Créer une base MySQL (créée automatiquement au premier lancement) et renseigner l'URL, l'utilisateur et le mot de passe dans `application.properties`.
2. Définir le secret JWT par variable d'environnement : `JWT_SECRET`.
3. Backend (port 6060) : `./mvnw spring-boot:run`.
4. Frontend : `npm install` puis `ng serve` (port 4200).

## Captures d'écran

Captures de l'application avec des données de démonstration fictives.

![authentification](screenshots/authentification.png)

![tableau-de-bord](screenshots/tableau-de-bord.png)

![liste-dossiers](screenshots/liste-dossiers.png)

![consultation-dossier](screenshots/consultation-dossier.png)

![gestion-documents](screenshots/gestion-documents.png)

![calendrier-activites](screenshots/calendrier-activites.png)

![divisions](screenshots/divisions.png)

![services](screenshots/services.png)
