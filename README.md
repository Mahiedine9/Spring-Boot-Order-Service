# 🚧 Projet SRA1 — Groupe B

Ce dépôt contient l'application du projet de semestre : préparation et retrait des commandes.
Il est composé de trois modules principaux :

- `authservice` : gestion des employés / authentification.
- `preparation` : gestion de la préparation des commandes (catalogue produits, listes de prélèvement, zones de préparation).
- `withdrawal` : gestion du retrait des commandes (quais de livraison, check‑in client, génération et scan de tickets).

Ce README explique l'architecture, le rôle de chaque module, le flux événementiel (Kafka), l'initialisation de la base de données, et donne des exemples pratiques pour démarrer et tester.

---

## 📐 Architecture générale

L'application suit une architecture hexagonale (ports & adapters) :

- Domaine (`domain`): modèles métier immuables, règles et exceptions.
- Application (`application`): logique métier orchestrant les opérations (services comme `OrderService`, `CheckInService`, `PickupTicketService`).
- Ports (`domain.port`): interfaces abstraites pour l'accès aux données et aux composants externes.
- Adapters / Infra (`infra`): implémentations concrètes des ports (JPA, in‑memory, REST clients, Kafka producers/consumers).
- Controller / API (`controller`): points d'entrée HTTP REST exposés par Spring Boot.

Cette séparation permet de tester la logique métier indépendamment des mécanismes d'infrastructure et de remplacer facilement une implémentation.

---

## 🛠 Technologies

Ce projet utilise les technologies and frameworks suivants:

- 🟢 **Spring Boot** – core framework for building REST APIs and microservices  
  (`spring-boot-starter-web`, `spring-boot-starter-security`, `spring-boot-starter-data-jpa`, `spring-boot-starter-jdbc`)

- 🔐 **Spring Security & OAuth2** – authentication and authorization  
  (`spring-boot-starter-oauth2-resource-server`, `spring-security-test`)

- 🐘 **PostgreSQL** – relational database for persistence  
  (`postgresql`)

- 🎵 **Kafka** – event-driven communication between services  
  (`spring-kafka`)

- 🔑 **JSON Web Tokens (JWT)** – token-based authentication  
  (`jjwt-api`, `jjwt-impl`, `jjwt-jackson`)

- ✍️ **Lombok** – boilerplate code reduction for models  
  (`lombok`)

- ✅ **Hibernate Validator** – bean validation  
  (`hibernate-validator`)

- ⚡ **Spring DevTools** – hot reload for development  
  (`spring-boot-devtools`)

- 🧪 **Testing & BDD** – unit and integration testing with JUnit and Cucumber  
  (`spring-boot-starter-test`, `junit-platform-suite`, `cucumber-java`, `cucumber-spring`, `cucumber-junit-platform-engine`)

- 📜 **Jakarta Annotations** – standard annotations  
  (`jakarta.annotation-api`)

---

## 🧩 Modules

### authservice
- Rôle : gestion des employés, authentification et autorisation.
- Table principale : `auth_db.employees` (employé, login, rôle, etc.).
- Utilisé par les modules `withdrawal` et `preparation` pour vérifier les droits (ex : rôle `ADMIN` pour gérer les quais).

Endpoints (exemples) :
- POST /auth/login
- GET /employees

### preparation
- Rôle : gérer le catalogue produit et les zones de préparation ; produire des événements lorsqu'une commande est prête.
- Composants : services de génération de listes de prélèvement, validation d'allées, gestion des zones.
- Événement notable : lorsqu'une commande est prête, le module publie un message (Kafka) pour prévenir `withdrawal`.

Endpoints (exemples) :
- GET /products
- POST /preparation/{orderId}/ready (simule la commande prête)

### withdrawal
- Rôle : orchestrer le retrait des commandes.
  - Gestion des quais de livraison (CRUD des quais).
  - Check‑in client (assignation d'un quai, génération d'un ticket avec barcode).
  - Scan du ticket (vérification du client et de la commande au quai).
  - Validation de la livraison (libération du quai, mise à jour du statut de la commande).
- Persistence : JPA/DAO pour `orders`, `delivery_docks`, `pickup_tickets`, `clients`.
- Kafka consumer : met à jour l'état des commandes lorsque le module `preparation` publie une commande prête.

---

## 📢 Flux événementiel (Kafka)

Le projet utilise Kafka pour propager les événements entre `preparation` et `withdrawal`.
Composants et topics typiques :

- Topic `orders.ready` : message publié par `preparation` lorsque la commande est prête.
  - Payload : `{ "orderId": 123, "readyAt": "2025-10-21T..." }`
- `withdrawal` consomme ce topic et met à jour l'état de `orders` (`READY_TO_DELIVER`).

---

## 🛢 Base de données

Le script d'initialisation se trouve dans `script/sql/init_schema.sql` et crée les schémas/tables :
- `preparation_db.products`, `preparation_db.preparation_zone`, `preparation_db.orders`
- `withdrawal_db.delivery_docks`, `withdrawal_db.orders`, `withdrawal_db.clients`, `withdrawal_db.pickup_tickets`
- `auth_db.employees`

---

## 📬 Collections Postman

Le dossier `/script/postman` contient deux collections **Postman** pour tester les API des différents modules :

- 🧑‍💼 `preparation.postman_collection.json` – endpoints pour la préparation de commandes
- 📦 `withdrawal.postman_collection.json` – endpoints pour le retrait des commandes.

Ces collections permettent de tester facilement les API sans avoir à écrire de code. Il suffit d'importer les fichiers dans Postman et d'exécuter les requêtes.

---

## 🐳 Démarrage

Le projet est conçu pour être démarré via Docker Compose :

```bash
# Démarrer tous les services depuis la racine du projet
docker compose up --build -d
```

---

## ⚠️ Difficultés rencontrées

Kafka non intégré dans l’application principale : le module principal n’implémente pas Kafka car cela cohabite mal avec Gherkin/Cucumber durant les tests (lifecycle Spring, initialisation des consumers/producers, gestion du broker/ports et synchronisation des scénarios).

Implémentation côté withdrawal-kafka : l’intégration Kafka est réalisée sur la branche `withdrawal-kafka`

État des tests : cependant, depuis cette séparation, les tests ne passent plus. Une stabilisation de la configuration de test (context Spring, beans Kafka, topics) est à prévoir.

---

## 🧪 Tests

- Exécuter les tests unitaires / d'intégration via Maven:

```bash
mvn clean test
```

---

## 👤 Équipe

- Lucas Deloison
- Quentin Robert
- Houssam Loukili
- Mahiedine Ferdjoukh

---
