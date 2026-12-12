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



## 🔗 REST API Endpoints

Base URL:

```text
http://localhost:PORT
```

### 1. Passenger Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/auth/passenger/registration` | Register a new passenger |
| POST | `/api/v1/auth/passenger/login` | Authenticate passenger |
| POST | `/api/v1/auth/passenger/logout` | Passenger logout |

### 2. Driver Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/auth/driver/registration` | Register a new driver |
| POST | `/api/v1/auth/driver/login` | Authenticate driver |

## 📌 API Usage

### Passenger Registration

**POST**
```http
/api/v1/auth/passenger/registration
```

Example request:

```json
{
  "email": "passenger@example.com",
  "password": "Password@123"
}
```

### Passenger Login

**POST**
```http
/api/v1/auth/passenger/login
```

Example request:

```json
{
  "email": "passenger@example.com",
  "password": "Password@123"
}
```

Expected behavior:
- Validate passenger credentials.
- Generate JWT after successful authentication.
- Set JWT in an HTTP-only cookie.
- Return login response.

### Driver Registration

**POST**
```http
/api/v1/auth/driver/registration
```

Example request:

```json
{
  "email": "driver@example.com",
  "password": "Password@123"
}
```

*Adjust request fields according to your actual DTO.*

### Driver Login

**POST**
```http
/api/v1/auth/driver/login
```

Expected behavior:
- Verify driver credentials.
- Generate JWT upon successful authentication.
- Set the JWT cookie.
- Return authentication response.

## 🔐 Security Design

### JWT Authentication

The service uses JSON Web Tokens to authenticate users across the Ride Booking ecosystem.

JWT can contain claims such as:

- Subject (email or user identifier).
- User role.
- Account type (PASSENGER / DRIVER).
- Expiration timestamp.

### HTTP-only Cookies

JWT tokens are stored in HTTP-only cookies to prevent JavaScript from directly accessing the token.

Recommended production cookie configuration:

- `HttpOnly = true`
- `Secure = true`
- `SameSite = Lax` or an appropriate cross-site policy.
- Configured expiration time.

### Password Security

Passwords should never be stored as plain text.

Spring Security's `PasswordEncoder` is used to hash passwords before persistence and verify them during login.

### Stateless Authentication

The service uses stateless authentication, where each request is authenticated using the JWT rather than relying on an HTTP session.

## ⚙️ Running the Application

### Prerequisites

- Java 25
- MySQL 9.x
- Gradle
- IntelliJ IDEA (recommended)

### 1. Clone the Repository

```bash
git clone https://github.com/Rocky0412/ride-booking-auth-service.git

cd ride-booking-auth-service
```

### 2. Configure Database

Update `application.properties` with your MySQL configuration.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ride_booking_auth
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 3. Run the Application

```bash
./gradlew bootRun
```

The application will start at:

```text
http://localhost:8085
```

## 🧪 Testing

You can test the authentication APIs using Postman.

Recommended test sequence:

1. Register a passenger.
2. Login as a passenger.
3. Verify the JWT cookie.
4. Access a protected endpoint.
5. Register a driver.
6. Login as a driver.
7. Verify driver authentication.

## 🔮 Future Enhancements

- Refresh Token implementation.
- Role-based authorization.
- Token expiration and renewal.
- Centralized authentication across microservices.
- API Gateway integration.
- Redis-based token blacklist for logout.
- Rate limiting and brute-force protection.
- Email and OTP verification.

## 👨‍💻 Author

**Rocky Tapader**

GitHub: [Rocky0412](https://github.com/Rocky0412)

---

⭐ If you find this project useful, consider giving it a star!
