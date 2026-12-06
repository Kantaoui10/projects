# Nabta Sahara

Plateforme web d'agriculture intelligente pour les régions désertiques (Es-Smara et villes voisines). L'application aide l'agriculteur à gérer ses parcelles, estimer ses besoins en eau et suivre des recommandations d'irrigation basées sur la météo.

> Le code source est dans des dépôts privés. Ce dossier présente le projet : fonctionnalités, architecture et maquettes de l'interface (données de démonstration).

## Fonctionnalités

- Authentification, profil et isolation des données par utilisateur
- Gestion des parcelles (cultures : blé, dattes, tomates) avec dessin sur carte
- Estimation quotidienne des besoins en eau (ET0 × Kc) et suivi d'un quota d'eau
- Historique d'irrigation lié aux recommandations
- Météo (Open-Meteo) et recommandations intelligentes : génération, synchronisation, statut
- Alertes (cloche de notifications)
- Tableau de bord et assistant IA local
- Trois langues (arabe, français, anglais), mode clair et sombre

## Architecture

| Couche | Technologies |
| --- | --- |
| Frontend | Angular (composants standalone, services, RxJS/Signals, interceptors, guards) |
| Backend | Spring Boot, Java 21, JPA/Hibernate |
| Base de données | MySQL |
| Services externes | Open-Meteo (météo), Ollama avec qwen2.5:1.5b (assistant IA local) |

## Sécurité

- Sessions stockées en base avec jeton haché et date d'expiration
- Déconnexion côté serveur, jeton de réinitialisation de mot de passe à usage unique
- Contrôle de propriété sur les parcelles, les irrigations et les recommandations
- Secrets hors du dépôt (fichier de configuration ignoré par git)

## Maquettes de l'interface (Figma)

| | |
| --- | --- |
| ![Connexion](screenshots/connexion.png) | ![Tableau de bord](screenshots/tableau-de-bord.png) |
| ![Parcelles](screenshots/parcelles.png) | ![Irrigation](screenshots/irrigation.png) |
| ![Météo](screenshots/meteo.png) | ![Recommandations](screenshots/recommandations.png) |

## Auteur

Kantaoui, ingénieur en génie informatique.
