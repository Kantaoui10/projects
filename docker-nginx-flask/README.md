# Docker — Nginx + backend Flask

Application multi-conteneurs orchestrée avec Docker Compose : un serveur Nginx qui sert une page statique et un backend Python (Flask) sur un réseau dédié.

| | |
|---|---|
| **Contexte** | Projet académique — DevOps (5A) |
| **Technologies** | Docker, Docker Compose 3.8, Nginx, Python 3.9, Flask 2.3.2 |

## Architecture

| Service | Image / build | Port hôte → conteneur | Rôle |
|---|---|---|---|
| `nginx` | `nginx:latest` (`./nginx/dockerfile`) | 80 → 80 | Sert `index.html` |
| `backend` | `python:3.9-slim-buster` (`./python/dockerfile`) | 5000 → 5000 | API Flask (route `/`) |

- Les deux services partagent le réseau bridge `app-network`.
- Deux volumes nommés (`nginx-data`, `python-data`) conservent les fichiers.
- `nginx` dépend de `backend` (`depends_on`).

## Structure

```
├── docker-compose.yaml
├── nginx/    dockerfile, index.html
└── python/   dockerfile, app.py, requirements.txt
```

## Lancer le projet

```bash
docker compose up --build
```

- Page Nginx : `http://localhost`
- Backend Flask : `http://localhost:5000` (répond « hey from python backend »)

Arrêter et nettoyer : `docker compose down -v`.
