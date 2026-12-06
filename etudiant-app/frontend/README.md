# Etudiant App — frontend Angular

Interface web de gestion des étudiants et des filières. Elle consomme l'API REST [backend Spring Boot](../backend).

| | |
|---|---|
| **Contexte** | Projet académique — Développement Web Avancé (5A) |
| **Technologies** | Angular 16, TypeScript 5.1, RxJS 7.8, Bootstrap 5.3, HttpClient |

## Fonctionnalités

- Liste des étudiants, ajout d'un étudiant (avec choix de la filière).
- Liste des filières, ajout d'une filière.
- Le service `EtudiantService` expose aussi la consultation par identifiant, par filière, la modification et la suppression.

## Routes

| Route | Composant |
|---|---|
| `/` | redirige vers `/etudiants` |
| `/etudiants` | `ListEtudiantComponent` |
| `/etudiants/add` | `AddEtudiantComponent` |
| `/filieres` | `ListFiliereComponent` |
| `/filieres/add` | `AddFiliereComponent` |

## Structure

```
src/app/
├── components/
│   ├── etudiant-ui/   list-etudiant, add-etudiant
│   └── filiere-ui/    list-filiere, add-filiere
├── models/            etudiant.ts, filiere.ts
└── services/          etudiant.service.ts (+ service des filières)
```

Le modèle `Etudiant` : `id?`, `cin`, `nomComplet`, `dateNaissance`, `filiere`.

## Lancer le projet

1. Démarrer le backend (port 5050, voir son README).
2. Installer et lancer le frontend :
   ```bash
   npm install
   ng serve
   ```
3. Ouvrir `http://localhost:4200`.

L'URL de l'API (`http://localhost:5050/universiapolis/etudiants`) est définie dans le service `etudiant.service.ts`.
