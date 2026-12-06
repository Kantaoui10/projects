# Etudiant App — gestion des étudiants et des filières

Application full-stack : une API REST Spring Boot et une interface Angular qui la consomme.

```
┌───────────────────┐   HTTP / JSON    ┌────────────────────┐        ┌───────┐
│  frontend/        │ ───────────────► │  backend/          │ ─JPA─► │ MySQL │
│  Angular 16       │  :4200 → :5050   │  Spring Boot 3.4   │        └───────┘
└───────────────────┘                  └────────────────────┘
```

| Partie | Dossier | Technologies |
|---|---|---|
| API REST | [`backend/`](backend) | Java 21, Spring Boot 3.4.1, Spring Data JPA, Lombok, MySQL |
| Interface web | [`frontend/`](frontend) | Angular 16, TypeScript, Bootstrap 5 |

## Fonctionnalités

- Gestion des **étudiants** (CIN, nom complet, date de naissance, filière) : liste, ajout, modification, suppression, recherche par filière.
- Gestion des **filières** : liste, ajout, modification, suppression.
- Relation `Filière 1 — N Étudiants` (JPA `@OneToMany` / `@ManyToOne`).

## Démarrage rapide

1. **Backend** (port 5050) : voir [`backend/README.md`](backend/README.md).
   ```bash
   cd backend && ./mvnw spring-boot:run
   ```
2. **Frontend** (port 4200) : voir [`frontend/README.md`](frontend/README.md).
   ```bash
   cd frontend && npm install && ng serve
   ```

## Captures d'écran

Voir le dossier [`screenshots/`](screenshots) lorsqu'il est présent.
