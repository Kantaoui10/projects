# Etudiant Service — API REST (Spring Boot)

API REST de gestion des étudiants et des filières, consommée par le [frontend Angular](../frontend).

| | |
|---|---|
| **Contexte** | Projet académique — Développement Web Avancé (5A) |
| **Technologies** | Java 21, Spring Boot 3.4.1, Spring Web, Spring Data JPA, Lombok, MySQL (H2 disponible pour les tests) |

## Modèle de données

- **Filiere** : `id`, `libelle`, liste d'étudiants (`@OneToMany`, ignorée en JSON pour éviter les boucles).
- **Etudiant** : `id`, `cin`, `nomComplet`, `dateNaissance`, `filiere` (`@ManyToOne`, clé étrangère `filiere_id`).

## Endpoints

Préfixe commun : `/universiapolis`

| Méthode | URL | Description |
|---|---|---|
| GET | `/etudiants` | Liste de tous les étudiants |
| GET | `/etudiants/{id}` | Un étudiant par identifiant |
| GET | `/etudiants/filiere/{id}` | Étudiants d'une filière |
| POST | `/etudiants` | Créer un étudiant |
| PUT | `/etudiants/{id}` | Modifier un étudiant |
| DELETE | `/etudiants/{id}` | Supprimer un étudiant |
| GET | `/filieres` | Liste des filières |
| GET | `/filieres/{id}` | Une filière par identifiant |
| POST | `/filieres` | Créer une filière |
| PUT | `/filieres/{id}` | Modifier une filière |
| DELETE | `/filieres/{id}` | Supprimer une filière |

CORS est ouvert pour permettre l'appel depuis Angular en développement.

## Architecture

Architecture en couches :

```
entities/   Etudiant, Filiere (JPA + Lombok)
dao/        EtudiantRepository, FiliereRepository (Spring Data JPA)
metier/     IEtudiantMetier, IFiliereMetier + implémentations (logique métier)
web/        EtudiantController, FiliereController (@RestController)
```

## Lancer le projet

1. Configurer la source de données (MySQL ou H2) dans `src/main/resources/application.properties`. Le frontend attend l'API sur le port **5050** : `server.port=5050`.
2. Démarrer :
   ```bash
   mvn spring-boot:run
   ```
3. Tester, par exemple : `http://localhost:5050/universiapolis/etudiants`.
