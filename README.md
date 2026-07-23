# JavaBookStore
A RESTful bookstore backend structured using Clean Architecture principles. built with Java 25, Spring Boot 4, and PostgreSQL 18. Designed as a portfolio project demonstrating clean architecture principles, JWT-based authentication, and containerized deployment via Docker.

---

## Features
- JWT authentication
- Role-based authorization (CUSTOMER - ADMIN)
- Book CRUD operations 
- Pagination
- Rate limiting
- BCrypt password hashing
- RFC 9457 error responses
- Docker deployment

## Project Structure
src/main/java/com/bookstore/javabookstore/ \
├── domain/ \
│   ├── exception/ \
│   ├── model/ \
│   ├── repository/ \
│   └── service/ \
├── application/ \
│   └── usecase/ \
│       ├── book/ \
│       └── user/ \
├── infrastructure/ \
│   ├── config/ \
│   ├── persistence/ \
│   │   ├── entity/ \
│   │   ├── mapper/ \
│   │   └── repository/ \
│   └── security/ \
└── presentation/ \
├── controller/ \
└── dto/ \
├── request/ \
└── response/ 

## Architecture
The project enforces clean architecture with four layers. Dependencies flow inward; infrastructure depends on application, application depends on domain, domain depends on nothing outside itself and is the main foundation.

[![](https://mermaid.ink/img/pako:eNqdV-tu4kYUfpWRq6121RAg4RZUReXiECLTpQarakN_DPYYpjEe73icXZrk7z7Aqk-4T9IzvmHGJtsWKRE-5zvfnDlX86TZzCFaX9twHGzRcrjiKx_BJ4zWiWilzTkJiS-woMxHBt4TvtIymPwMRvcrbRCJ7Yj5gjPPI_zHNa9fz98vlqiOA1rHoKxzsqGhqNZ5bEP9lfZHkXYoaYeMPSi0E31Zl-b1ubWsj3VDX-qxPGZbAz5UiCb6LTBNPLbGnv7JJoG8yC32nYzRvBmhq1a7i3TOGUcmCQPmh0TlGS_fAw_8DxMr8iEioahncLCzGXeKVsR35NeKmA6CwKN2IaSohizgGOH43OKxpiUDYabRA5D8kzjFPSPGGTKS1YDB0JKJchwZ1GrIJIZMiJCQsBpjxRgrcLAgp5nGMWpMPHIKdTo4Y7bD9BCXEeMEDaOQ-iQMkbygfRyh8ew-N5pBOXtJguSx6FmGlavOmXFEAxZSwfgeTX2IrIttcjA8aGORJDmIVLoF0C0If6Q2UbnmOAw_Qlnc4nCbltuSPRA_hatM-uEmeakmRLLBoAvTornB1CNODkkLMmQRtwn0iwvFJaq1PzNxwyJfsZ36j9ijztQPooPdv0rW1Hc5DgWPbBFBnrKkTXeBR3bZ2FBKumC-IHbEqdij75G84TFOfu5-XUJM7j6KNGKxuzRjD9Er0UymyG9yjNh8H4iKXBSIjrUVVKZpZA1mQu0bdEezcaZDxjwoTfuBRSIr0RLBIiZY0I0fBSrDdF5bQ384aLnlTAiP-pukFiP7gYjWn-gHmA2uS6AJFGYlNerwJjyUg8OX0SkFx5ymM_ZQ2zJxamiOERU3s2Ki4yapInq1jWKP7uaD1KW7ACtNuAg4hAWNscAIcFV-JObymP9jPpylZ89wEKSJSbvx6-e_kQ7tJyqvP0sP_Y92Qz09L0HEdj-dPkVPT_km-vWSkAFYx7NYPWE8vH8LJcNCseFk8YuBmr34lHirIrDykvaLwIn0eaW9qzq6wos3b9DRm8TXz19QYQ1msMEI1WrXcuspEuMgGSYSWGiKZFKSWCXJuGyl3yqOFtez9DNN5ttku8CsykuLkvBdZgg-JyfMShKzJFlkEqNkZZSsjJIV3F2xyiW51aSEmZQwVgljlTDjEmZ8hCkELq_6L4X9lVvNEiM9F5iKII-OXrq5_kqKoB5DpCyit48UI5ov41KSYDF8OycFkHESBHtB8U1xhSq7MKs-c5ocIoeRKjukI5VYBVQuy1HDJLTDPG5WIrByAexRVDuvXT8fxvFz4TJw01PqYgMftknSF9koyVjAybTJckeORQWy5G17K1_EYS7nJarfVidcbkzkyZVZQMNKTdy24aWHbiDaDnIZfy7OD_MUJp0o-UuN2HtEFqlLPa__HWm6bddVlOZrysVrSj1Vwg5fE6Ioh5nykrTd9rFSJi4zBX3jWCvzdlorr35au1C02hn8DKSO1ofKJWfajnBoZnjUnqTVSoMX0B0M_D58dYiLI0_ACvFfwCzA_u-M7TJLzqLNVuu72AvhKYp_KowphgW0y6Uc1gPhI3gVFVq_c9WNSbT-k_ZJ6zdbzfNuo9vqXTWal51us9c70_Ygblyedy4al73WRbNz2eh1Xs60v-JjL84vOt1266Ld67Q6UvnyD_qWmpo?type=png)](https://mermaid.live/edit#pako:eNqdV-tu4kYUfpWRq62yagiBAGFRFRWDQ4igSw1W1Yb-GOwxTGM83vE4uzTJ332AVZ9wn6RnfMOMDdsWKRE-5zvfnDlX86zZzCFaT1tzHGzQQl_ypY_gE0arRLTUZpyExBdYUOajCd4RvtQymPz0Bw9LrR-JzYD5gjPPI_zHFa_fzN7PF6iOA1rHoKxzsqahqNZ5bE39pfZHkVaXtDpjjwrtyFjUpXl9Zi3qQ2NiLIxYHrOtAB8qRCPjDphGHlthz_hkk0Be5A77TsZo3g7Qu1b7GhmcM45MEgbMD4nKM1y8Bx74HyZW5ENEQlHP4GBnM-4UrYjvyK8VMe0HgUftQkhRDVnAMcDxucVjTUsGwkyjByD5J3GKe5MYN5GRrAb0dUsmynFkUKshoxgyIkJCwmqMFWOswMGCHGcaxqgh8cgx1PHgDNkW031cBowTpEch9UkYInlB-zBCw-lDbjSFcvaSBMlj0YsMK1edM-OIBiykgvEdGvsQWRfbZG-418YiSbIXqXRzoJsT_kRtonLNcBh-hLK4w-EmLbcFeyR-CleZjP1N8lJNiGSDQRemRXOLqUecHJIWZMgibhPoFxeKS1Rrf2bilkW-Yjv2n7BHnbEfRHu7f5Wsse9yHAoe2SKCPGVJG28Dj2yzsaGUdMF8TuyIU7FD3yN5w0Oc_Nz_uoCY3H8UacRid2nGHqIT0UymyG9yjNh8F4iKXBSIDrUVVKY5yRrMhNqf0C3NxpkBGfOgNO1HFomsREsE85hgTtd-FKgM41ltBf3hoMWGMyE86q-TWozsRyJaf6IfYDa4LoEmUJiV1KjDm_BQDg5fRqcUHHOczth9bcvEqaE5RFTczIqJDpukiuhkG8Ue3c_6qUv3AVaacB5wCAsaYoER4Kr8SMzlMf_HXJ-mZ09xEKSJSbvx6-e_kQHtJyqvP00P_Y92upGelyBiu5-On2Kkp3wTfbokZABW8SxWTxjqD2dQMiwUa07mv0xQoxufEm9VBFZe0n4ROJE-L7W3VUdXePHmDTp4k_j6-QsqrMEM1h-gWu1Gbj1FMtlL9EQCC02RjEoSqyQZlq2MO8XR4nqWfqbJPEu2C8yqvLQoCd9mhuBzcsK0JDFLknkmmZSsJiWrSckK7q5Y5ZLcalTCjEoYq4SxSphhCTM8wBQCl1f9l8L-yq2miZGRC0xFkEfHKN3cOJEiqMcQKYvo7IliRPNlXEoSLIZv56QAmhwFwV5QfFNcocouzKrPHCeHyGGkyvbpSCVWAZXLcpSehFbP42YlAisXwB5FtYvazct-HL8ULgM3PaYuNvB-myR9kY2SjAWcTJssd-RQVCBL3rY38kUc5nJeosZddcLlxkSeXJkFNKzUxG0bXnroGqLtIJfxl-L8MI9h0omSv9SInUdkkbrU83rfkYbbdl1FaZ5Szk8pjVQJO3xFiKLUM-UVabvtQ6VMXGYK-stDrczbca28-nHtXNFq5_AzkDpaDyqXnGtbwqGZ4VF7llZLDV5AtzDwe_DVIS6OPAErxH8FswD7vzO2zSw5i9YbrediL4SnKP6pMKQYFtA2l3JYD4QP4FVUaL1OpxWTaL1n7ZPWazY6F9eX163uu8vGVee60e2eazut1-pedJqXV53GVbPbaLZfz7W_4kObF83OdbvVbHc7rQ7YXr3-A8hYmjU)

| Layer          | Responsibility                                                        |
|----------------|-----------------------------------------------------------------------|
| domain         | Business models and rules. No framework dependencies. Just pure Java. |
| application    | Use cases. Orchestrates domain objects. No HTTP, no JPA.              |
| infrastructure | Framework and technology concerns and implementations.                |
| presentation   | HTTP boundary.                                                        |

| Package                             | Description                                                            |
|-------------------------------------|------------------------------------------------------------------------|
| domain.model                        | Book, User (rich domain objects with validation)                       |
| domain.repository                   | Repository interfaces (contracts, not implementations)                 |
| domain.service                      | Service interfaces (PasswordHasher, TokenService, LoginAttemptService) |
| domain.exception                    | Domain exceptions mapped to HTTP status codes                          |
| application.book                    | AddBookUseCase, GetBooksUseCase, UpdateBookUseCase, DeleteBookUseCase. |
| application.user                    | RegisterUserUseCase, LoginUseCase.                                     |
| infrastructure.config               | Bean wiring for use cases.                                             |
| infrastructure.persistence          | JPA entities, Spring Data repositories, mappers.                       |
| infrastructure.security             | JWT, Bcrypt, rate limiting, Spring Security config.                    |
| presentation.controller             | AuthController, BookController.                                        |
| presentation.dto                    | Request and response records.                                          |
| presentation.GlobalExceptionHandler | Maps domain exceptions to RFC 9457 ProblemDetail responses.            |

---

## Tech Stack
| Technology       | Stack                                     |
|------------------|-------------------------------------------|
| Language         | Java 25                                   |
| Framework        | Spring Boot 4 / Spring Framework 7        |
| Security         | Spring Security  , jjwt                   |
| Persistence      | Spring Data JPA, Hibernate, PostgreSQL 18 |
| Password hashing | BCrypt                                    |
| Rate limiting    | Bucket4j + Caffeine cache                 |
| Containerization | Docker, Docker Compose                    |
| Version Control  | Git                                       |

---

## Security Design
**Authentication** uses stateless JWT (HS256). Tokens are issued on login and contain `userId`, `email`, `username`, and `role` claims. No server-side session is maintained.

**Password handling**: raw passwords never enter the domain layer; this keeps cryptographic concerns outside the business domain. The infrastructure layer hashes with Bcrypt before passing the hash to `User.create()`.

**Rate limiting**:
- Signup: 10 requests per IP per 2 hours (Caffeine Cache-backed per-IP bucket, evicts after 2 hours of inactivity, max 10,000 tracked IPs)
- Login: 10 failed attempts per email triggers a 2-hour lockout (in-memory, resets on server restart, doesn't allow actual user to get punished)
- Bucket4j implements the Token Bucket algorithm for request throttling

**Design tradeoffs**:
- JWT logout is client-side only (token deletion). Server-side invalidation would require a denylist (Redis), which is out of scope.
- Login lockout resets on server restart. Persistent lockout would require a DB-backed store like Redis.
- `ddl-auto=update` is used for development convenience. Production should use Flyway migrations.
- Role-based route enforcement is not yet implemented at the API level.

---

## API Reference
All endpoints return `application/json`. Errors follow RFC 9457 ProblemDetail format to provide detailed error breakdown.

### Auth -- `/api/auth`

POST `/api/auth/register` **Register a new user** \
POST `/api/auth/login` **Login and receive JWT**

**Register request:** `Request Body`
```json
{
  "username": "user",
  "email": "username@example.com",
  "password": "securepassword"
}
```

**Register response (201):** `Response`
```json
{
  "id": "uuid",
  "username": "user",
  "email": "username@example.com",
  "role": "CUSTOMER"
}
```

**Login request:** `Request Body`
```json
{
  "email": "username@example.com",
  "password": "securepassword"
}
```

**Login response (200):** `Response`
```json
{
  "token": "abXY..."
}
```

### Books -- `/api/books`

GET `/api/books?page=0&pageSize=10` **List books (paginated format)**\
POST `/api/books` **Add a book**\
PUT `/api/books/{id}` **Update a book**\
DELETE `/api/books/{id}` **Delete a book**

**Create/Update request:** `Request Body`
```json
{
  "name": "Clean Code",
  "author": "Robert C. Martin",
  "pages": 431,
  "description": "A handbook of agile software craftsmanship."
}
```

**Book response:** `Response`
```json
{
  "id": "uuid",
  "name": "Clean Code",
  "author": "Robert C. Martin",
  "pages": 431,
  "description": "A handbook of agile software craftsmanship."
}
```

---

### Error responses (RFC 9457 ProblemDetail)
| Status                        | Thrown when                               |
|-------------------------------|-------------------------------------------|
| `400 -  Bad Request`          | **Validation failure**                    |
| `401 - Unauthorized`          | **Invalid credentials or locked account** |
| `404 -  Not Found`            | **Book ID does not exist**                |
| `409 - Conflict`              | **Email or username already registered**  |
| `429 - Too Many Requests`     | **Signup rate limit exceeded**            |
| `500 - Internal Server Error` | **Unexpected failure**                    |

---

## Running Locally

**Prerequisites:** Docker, Docker Compose.

1. Clone the repository
2. Create `.env` in the project root: \
`DB_PASSWORD=your_password` \
`JWT_SECRET=<base64-encoded 32-byte key — generate with: openssl rand -base64 32>`
3. Run:
```bash
docker compose up --build
```
4. API is available at `http://localhost:8085`

**Promoting a user to ADMIN** (admin must be set manually):
```sql
UPDATE users SET role = 'ADMIN' WHERE email = 'your@email.com';
```

---

## Running Without Docker

1. Ensure PostgreSQL is running locally on port 5432 with a `bookstore` database
2. Copy `application.properties.example` to `src/main/resources/application.properties` and fill in values
3. Run: `./mvnw spring-boot:run`

Kindly refer to `application.properties.example` inside `src/main/java/com/bookstore/javabookstore/` for a premade key file.

---
