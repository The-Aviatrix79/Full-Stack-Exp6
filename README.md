# Spring Boot JWT Authentication Backend

This project demonstrates JWT-based authentication with Spring Boot.

## Features
- Login endpoint that authenticates username/password and returns JWT.
- Protected endpoint that requires valid Bearer token.
- Stateless session handling with Spring Security and JWT filter.
- Logout endpoint that invalidates token using an in-memory blacklist.

## Tech Stack
- Java 17
- Spring Boot 3
- Spring Security
- JJWT (`io.jsonwebtoken`)
- Maven

## Project Structure

```text
src/
└── main/
    ├── java/com/example/jwtauth/
    │   ├── config/
    │   │   └── SecurityConfig.java
    │   ├── controller/
    │   │   ├── AuthController.java
    │   │   └── ProtectedController.java
    │   ├── dto/
    │   │   ├── AuthResponse.java
    │   │   ├── LoginRequest.java
    │   │   └── MessageResponse.java
    │   ├── security/
    │   │   └── JwtAuthenticationFilter.java
    │   ├── service/
    │   │   ├── CustomUserDetailsService.java
    │   │   ├── JwtService.java
    │   │   └── TokenBlacklistService.java
    │   └── JwtAuthApplication.java
    └── resources/
        └── application.properties
```

## Configuration
Set JWT secret as env variable for production:

```bash
JWT_SECRET=<base64-encoded-strong-secret>
```

A local fallback exists in `application.properties` for demo use.

## Demo Credentials
- Username: `user123`
- Password: `password123`

## Run the Project

```bash
mvn spring-boot:run
```

Server runs on `http://localhost:5000`.

## API Endpoints

### 1. Login
- Method: `POST`
- URL: `http://localhost:5000/api/auth/login`
- Body:

```json
{
  "username": "user123",
  "password": "password123"
}
```

- Success response:

```json
{
  "token": "<jwt>",
  "type": "Bearer",
  "expiresInSeconds": 3600
}
```

### 2. Protected Route
- Method: `GET`
- URL: `http://localhost:5000/api/protected`
- Header:

```text
Authorization: Bearer <jwt>
```

- Success response:

```json
{
  "message": "You accessed a protected route.",
  "username": "user123"
}
```

### 3. Logout (Token Invalidation)
- Method: `POST`
- URL: `http://localhost:5000/api/auth/logout`
- Header:

```text
Authorization: Bearer <jwt>
```

- Success response:

```json
{
  "message": "Logged out successfully. Token invalidated."
}
```

After logout, using the same token on `/api/protected` will fail.

## Postman Demonstration Steps
1. Send login request and copy returned token.
2. Call protected route with `Authorization: Bearer <token>` and verify success.
3. Call logout with same token.
4. Call protected route again with same token and verify unauthorized.

## Screenshot Submission
Place screenshots under:
- `docs/screenshots/01-login-success.png`
- `docs/screenshots/02-protected-with-token.png`
- `docs/screenshots/03-logout-and-invalid-token.png`

See `docs/screenshots/README.md` for the exact checklist.
