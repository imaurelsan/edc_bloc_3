# BAB - Book a Book API

Projet backend realise dans le cadre d'une etude de cas (Bloc 3).

Objectif: corriger des anomalies, ajouter une fonctionnalite demandee, et livrer avec un suivi Git (issues, branches, merge requests).

## Stack technique

- Java 21
- Spring Boot 3.3.1
- Spring Web
- Spring Data JPA
- H2 Database
- Maven Wrapper

## Structure du depot

Le code source principal est dans:

- edc_collective_bloc3/bab

## Ce qui a ete realise

- Correction de la regle de validite de reservation (7 jours)
- Correction du filtrage des reservations longues dans la liste utilisateur
- Ajout du endpoint d'inscription utilisateur
- Ajout de validations simples sur les donnees d'entree
- Documentation de suivi sur les points forts / limites de l'outil de suivi

## Lancer le projet

Depuis le dossier du projet:

```bash
cd edc_collective_bloc3/bab
./mvnw spring-boot:run
```

Sur Windows PowerShell:

```powershell
cd edc_collective_bloc3\bab
.\mvnw.cmd spring-boot:run
```

## Lancer les tests

```powershell
cd edc_collective_bloc3\bab
.\mvnw.cmd test
```

## API (exemples)

- GET /book
- GET /book/notget
- GET /book/{userId}

## Auteur

Projet realise par imaurelsan.
