# garage-app

Backend et web (Spring Boot, Thymeleaf, htmx) de la plateforme de gestion de garage.

## Prérequis
- JDK 21
- Docker (démarré)

## Lancer en local
    ./mvnw spring-boot:run

PostgreSQL démarre automatiquement via `compose.yaml`. Ouvrir http://localhost:8080
Sans Docker (PostgreSQL installé sur le PC), créer une fois la base :

    CREATE USER garage WITH PASSWORD 'garage';
    CREATE DATABASE garage OWNER garage;

Puis lancer (Windows CMD) :

    mvnw spring-boot:run "-Dspring-boot.run.arguments=--spring.docker.compose.enabled=false"

Si le port 8080 est occupé, ajouter `--server.port=8081` dans les arguments.

## Tests
    docker compose up -d
    ./mvnw verify

## Production
Profil `prod` (`SPRING_PROFILES_ACTIVE=prod`), variables `DB_URL`, `DB_USER`, `DB_PASSWORD`.

## Organisation
`dz.garage.<module>.{domain, application, infrastructure, web}` ; le commun est dans `dz.garage.shared`.
