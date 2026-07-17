# JavaBookStore
A production-structured RESTful bookstore backend built with Java 25, Spring Boot 4, and PostgreSQL 18. Designed as a portfolio project demonstrating clean architecture principles, JWT-based authentication, and containerized deployment via Docker.

## Architecture
The project enforces strict clean architecture with four layers. Dependencies flow inward — infrastructure depends on application, application depends on domain, domain depends on nothing outside itself and is the main foundation.

**domain**/          >> Business models and rules. No framework dependencies. Just pure Java. <br>
model/         >> Book, User (rich domain objects with validation) <br>
repository/    >> Repository interfaces (contracts, not implementations) <br>
service/       >> Service interfaces (PasswordHasher, TokenService, LoginAttemptService) <br>
exception/     >> Domain exceptions mapped to HTTP status codes.

**application**/     >> Use cases. Orchestrates domain objects. No HTTP, no JPA. <br>
usecase/book/  >> AddBookUseCase, GetBooksUseCase, UpdateBookUseCase, DeleteBookUseCase. <br>
usecase/user/  >> RegisterUserUseCase, LoginUseCase.

**infrastructure**/  >> Framework and technology concerns and implementations. <br>
config/        >> Bean wiring for use cases. <br>
persistence/   >> JPA entities, Spring Data repositories, mappers. <br>
security/      >> JWT, Bcrypt, rate limiting, Spring Security config.

**presentation**/    >> HTTP boundary. <br>
controller/    >> AuthController, BookController. <br>
dto/           >> Request and response records. <br>
GlobalExceptionHandler >> Maps domain exceptions to RFC 9457 ProblemDetail responses.

## Tech Stack
Language: Java 25 <br>
Framework: Spring Boot 4 && Spring 7 <br>
Security: JJWT && Spring Security <br>
Persistence: Spring JPA && Hibernate && PostgreSQL 18 <br>
Password Hashing: Bcrypt <br>
Rate Limiting: Bucket4j && Caffeine Cache <br>
Containerization: Docker <br>
Version Control: Git

## Security Design
**Authentication** uses stateless JWT (HS256). Tokens are issued on login and contain `userId`, `email`, `username`, and `role` claims. No server-side session is maintained by the server.

**Password handling**: raw passwords never enter the domain layer. The infrastructure layer hashes with BCrypt before passing the hash to `User.create()`.

**Rate limiting**:
- Signup: 10 requests per IP per 2 hours (Caffeine Cache-backed per-IP bucket, evicts after 2 hours of inactivity, max (10k)10,000 tracked IPs)
- Login: 10 failed attempts per email triggers a 2-hour lockout (in-memory, resets on server restart, doesn't allow actual user to get punished)

**Known tradeoffs**:
- JWT logout is client-side only (token deletion). Server-side invalidation would require a denylist (Redis), which is out of scope.
- Login lockout resets on server restart. Persistent lockout would require a DB-backed store like Redis.
- `ddl-auto=update` is used for development convenience. Production should use Flyway migrations.

## API Reference
All endpoints return `application/json`. Errors follow RFC 9457 ProblemDetail format to provide detailed error breakdown.