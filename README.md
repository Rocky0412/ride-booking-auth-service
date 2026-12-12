# Spring Boot Authentication Service

A centralized authentication microservice built using **Java, Spring Boot, Spring Security, and JWT** for a Ride Booking application. It provides separate authentication workflows for Passengers and Drivers while maintaining a centralized authentication layer.

## 🚀 Overview

The Authentication Service is responsible for managing user authentication and identity verification for the Ride Booking platform.

It supports:
- Passenger Registration and Login.
- Driver Registration and Login.
- JWT-based authentication.
- Secure password handling using Spring Security's `PasswordEncoder`.
- HTTP-only cookie-based JWT token handling.
- Separate authentication endpoints for Passengers and Drivers.
- Stateless authentication architecture.

## 🏗️ Architecture

The Authentication Service acts as a centralized authentication provider for the Ride Booking microservices ecosystem.

```text
                 Client / Frontend
                        |
                        |
                 Authentication
                        |
             +----------+----------+
             |                     |
       Passenger Auth         Driver Auth
             |                     |
       Registration            Registration
       Login                   Login
       Logout                  Logout
             |                     |
             +----------+----------+
                        |
                  JwtService
                        |
                 JWT Generation
                        |
               HTTP-only Cookie
                        |
             Protected Microservices
```

### Authentication Flow

1. The client sends registration credentials to the Authentication Service.
2. The service validates the request and securely stores the password using password hashing.
3. During login, the service verifies the supplied credentials.
4. Upon successful authentication, the JWT Service generates a JWT token.
5. The token is returned to the client through an HTTP-only cookie.
6. Subsequent requests use the JWT token for authentication.
7. Spring Security filters validate the token before allowing access to protected endpoints.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming Language |
| Spring Boot 4.2.0 | Backend Framework |
| Spring Security | Authentication and Authorization |
| Spring Data JPA | Database Persistence |
| JWT (JJWT) | Token Generation and Validation |
| MySQL | Relational Database |
| Gradle | Build Automation |
| REST API | Client-Service Communication |

## 📂 Project Structure

```text
AuthService/
│
├── src/main/java/org/example/authservice/
│   │
│   ├── Controllers/
│   │   ├── DriverAuthenticationController.java
│   │   └── PassengerAuthenticationController.java
│   │
│   ├── DTOS/
│   │   ├── Drivers/
│   │   │   └── DriverLoginDTO.java
│   │   ├── Passengers/
│   │   │   └── PassengerLoginDTO.java
│   │   ├── LoginDTO.java
│   │   └── LoginResponseDTO.java
│   │
│   ├── Entity/
│   │   ├── DriverAuth.java
│   │   └── PassengerAuth.java
│   │
│   ├── Repositories/
│   │   ├── DriverAuthRepository.java
│   │   └── PassengerAuthRepository.java
│   │
│   ├── Services/
│   │   ├── DriverService.java
│   │   ├── PassengerService.java
│   │   └── JwtUtilities/
│   │       └── JwtService.java
│   │
│   └── Config/
│       └── SecurityConfiguration.java
│
└── src/main/resources/
    └── application.properties
```

*Note: The structure above is illustrative; adjust it according to your actual project packages.*

## 🔗 REST API Endpoints

Base URL:

```text
http://localhost:8085
```

### 1. Passenger Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api
