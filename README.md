# Activité Pratique N1 — Microservice de gestion des comptes bancaires

> Cours : **Systèmes Distribués** — ENSET Mohammedia
> Objectif : reprendre la démarche de la vidéo « micro-service de gestion des comptes bancaires » et réaliser toutes les étapes demandées : Spring Boot, JPA/H2, Spring Data REST + projections, Swagger, DTOs/Mappers, couche Service et GraphQL.

## 1. Réponse au « Travail à faire »

| # | Consigne | Réalisation |
|---|----------|-------------|
| 1 | Projet Spring Boot (Web, Data JPA, H2, Lombok) | `pom.xml` : `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `h2`, `lombok` (Spring Boot 3.4.5, Java 17) |
| 2 | Entité JPA `Compte` | `model/Compte.java` (`id`, `solde`, `dateCreation`, `type`) + enum `TypeCompte` (`COURANT`, `EPARGNE`) |
| 3 | Interface `CompteRepository` (Spring Data) | `repository/CompteRepository.java` (`findByType`, `findBySoldeGreaterThan`) |
| 4 | Tester la couche DAO | `CompteRepositoryTest` (`@DataJpaTest` + H2) |
| 5 | Web service REST | `web/CompteRestController.java` (`/api/comptes`) |
| 6 | Tester avec un client REST (Postman) | `postman/Comptes-Banque.postman_collection.json` + `requests.http` |
| 7 | Documentation Swagger | SpringDoc OpenAPI (`/swagger-ui.html`, `/v3/api-docs`) + `config/OpenApiConfig.java` |
| 8 | API REST Spring Data REST + projections | `/data-rest/comptes` + projections `p1` (`CompteProjection`) et `p2` (`CompteProjectionDetail`) |
| 9 | DTOs et Mappers | `dto/CompteRequestDTO`, `dto/CompteResponseDTO`, `mapper/CompteMapper` |
| 10 | Couche Service | `service/ICompteService` + `service/CompteServiceImpl` (`@Transactional`) |
| 11 | Web service GraphQL | `web/CompteGraphQLController` + `resources/graphql/schema.graphqls` (console `/graphiql`) |

## 2. Architecture du projet

```
Activite-Pratique-N1-Comptes-Bancaires
├── pom.xml
├── Dockerfile
├── requests.http
├── postman/Comptes-Banque.postman_collection.json
└── src
    ├── main/java/ma/enset/sd/banque
    │   ├── BanqueApplication.java
    │   ├── config/         (OpenApiConfig, DataInitializer)
    │   ├── dto/            (CompteRequestDTO, CompteResponseDTO)
    │   ├── exceptions/     (CompteNotFoundException, GlobalExceptionHandler)
    │   ├── mapper/         (CompteMapper)
    │   ├── model/          (Compte, TypeCompte)
    │   ├── repository/     (CompteRepository, CompteProjection, CompteProjectionDetail)
    │   ├── service/        (ICompteService, CompteServiceImpl)
    │   └── web/            (CompteRestController, CompteGraphQLController)
    ├── main/resources      (application.properties, graphql/schema.graphqls)
    └── test/java/...       (DAO, Service, REST, GraphQL, contexte)
```

4 points d'entrée sur le même microservice (port **8081**) :

| Interface | URL de base | Technologie |
|-----------|-------------|-------------|
| API REST métier | `http://localhost:8081/api/comptes` | Spring Web MVC + DTOs |
| API REST générée | `http://localhost:8081/data-rest/comptes` | Spring Data REST (HAL + projections) |
| API GraphQL | `http://localhost:8081/graphql` (console `/graphiql`) | Spring for GraphQL |
| Documentation | `http://localhost:8081/swagger-ui.html` | SpringDoc OpenAPI |
| Console H2 | `http://localhost:8081/h2-console` | JDBC URL : `jdbc:h2:mem:banque-db`, user `sa`, sans mot de passe |

## 3. Lancement

```bash
# Depuis le dossier Activite-Pratique-N1-Comptes-Bancaires
mvn spring-boot:run
# ou
mvn clean package
java -jar target/banque-microservice-1.0.0.jar
```

Au démarrage, `DataInitializer` insère 4 comptes de démonstration (si la base est vide).

### Avec Docker

```bash
docker build -t banque-microservice .
docker run -p 8081:8081 banque-microservice
```

## 4. API REST — exemples

```bash
# Lister
curl http://localhost:8081/api/comptes

# Consulter
curl http://localhost:8081/api/comptes/1

# Rechercher par type
curl "http://localhost:8081/api/comptes/search?type=EPARGNE"

# Créer
curl -X POST http://localhost:8081/api/comptes \
  -H "Content-Type: application/json" \
  -d '{"solde": 12000.50, "type": "COURANT"}'

# Mettre à jour
curl -X PUT http://localhost:8081/api/comptes/1 \
  -H "Content-Type: application/json" \
  -d '{"solde": 20000, "type": "EPARGNE"}'

# Supprimer
curl -X DELETE http://localhost:8081/api/comptes/1
```

Les erreurs sont normalisées au format **RFC 7807 ProblemDetail** (`404` pour un compte inexistant, `400` avec le détail des champs invalides).

## 5. Spring Data REST et projections

```bash
# Collection HAL (projection par défaut p1)
curl http://localhost:8081/data-rest/comptes

# Projection p1 : id, solde, type
curl "http://localhost:8081/data-rest/comptes?projection=p1"

# Projection p2 : id, solde, dateCreation, type
curl "http://localhost:8081/data-rest/comptes?projection=p2"

# Méthodes de recherche exposées
curl "http://localhost:8081/data-rest/comptes/search/byType?type=COURANT"
curl "http://localhost:8081/data-rest/comptes/search/bySoldeGreaterThan?solde=5000"
```

## 6. GraphQL

Schéma : `src/main/resources/graphql/schema.graphqls`

```graphql
# Requêtes
query { comptes { id solde type dateCreation } }
query { compteById(id: 1) { id solde type } }
query { comptesByType(type: EPARGNE) { id solde type } }

# Mutations
mutation { addCompte(input: {solde: 3300, type: COURANT}) { id solde type dateCreation } }
mutation { updateCompte(id: 1, input: {solde: 9999, type: EPARGNE}) { id solde type } }
mutation { deleteCompte(id: 1) }
```

```bash
curl -X POST http://localhost:8081/graphql \
  -H "Content-Type: application/json" \
  -d '{"query": "{ comptes { id solde type dateCreation } }"}'
```

## 7. Tests

```bash
mvn test
```

| Test | Rôle |
|------|------|
| `CompteRepositoryTest` | Couche DAO (`@DataJpaTest`) |
| `CompteServiceImplTest` | Règles métier et mapping (Mockito) |
| `CompteRestControllerTest` | Contrôleur REST + gestion d'erreurs (`@WebMvcTest`) |
| `CompteGraphQLTest` | Requêtes et mutations GraphQL (`GraphQlTester`) |
| `BanqueApplicationTests` | Chargement du contexte Spring |

Résultat : **20 tests, 0 échec**.
