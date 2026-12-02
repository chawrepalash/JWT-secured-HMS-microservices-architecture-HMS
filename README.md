# 🏥 Hospital Management System — JWT-Secured Microservices

[![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.14%20%7C%204.0.6-brightgreen?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.0-6DB33F?logo=spring&logoColor=white)](https://spring.io/projects/spring-cloud)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-336791?logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![JWT](https://img.shields.io/badge/Auth-JWT%20(HS256)-000000?logo=jsonwebtokens&logoColor=white)](https://jwt.io/)
[![JavaFX](https://img.shields.io/badge/Client-JavaFX%20Desktop-blue)](https://openjfx.io/)

A **Hospital Management System (HMS)** built with a **JWT-secured Spring Boot microservices architecture**, **Netflix Eureka** service discovery, **Spring Cloud Gateway**, **PostgreSQL** persistence, and a **JavaFX desktop client**.

---

## 📖 What Is This Project About?

In a microservices architecture, different business capabilities (authentication, patient records, routing, service discovery) run as independent services instead of one large monolithic app.

This project demonstrates how those services work together securely:
1. Every service registers itself with **Eureka Server** so services can find each other by name instead of hardcoded IPs.
2. **Auth Service** issues signed **JSON Web Tokens (JWT)** when a user logs in.
3. **API Gateway** acts as the single secure entry point (`:9090`), validating the JWT on every protected request before routing traffic to **Patient Service**.
4. A **JavaFX Desktop Application** provides a graphical dashboard to log in, admit patients, and view patient records through the secured gateway.

---

## 🧭 System Architecture

```mermaid
flowchart LR
    Client["🖥️ JavaFX Desktop Client\n(clients/javafx-desktop)"]
    Bridge["🌐 HMS Bridge Service\n:8085 (Optional)"]
    Gateway["🛡️ API Gateway + JwtFilter\n:9090"]
    Auth["🔐 Auth Service\n:8081"]
    Patient["🏥 Patient Service\n:8082"]
    Eureka["📡 Eureka Server\n:8761"]
    DB[("🐘 PostgreSQL\nusers & patients")]

    Client -->|"1. POST /auth/login"| Auth
    Client -->|"2. GET/POST /patients (Bearer JWT)"| Gateway
    Bridge -->|"POST /patients"| Gateway
    Gateway -->|"Routes /auth/**"| Auth
    Gateway -->|"Validates JWT & routes /patients/**"| Patient
    Auth --- DB
    Patient --- DB
    Gateway -.->|"Service Discovery"| Eureka
    Auth -.->|"Registers"| Eureka
    Patient -.->|"Registers"| Eureka
```

### Request Flow
1. **Service Registration**: `auth-service`, `patient-service`, and `api-gateway` register with `eureka-server` (`http://localhost:8761/eureka`).
2. **Authentication**: The client sends credentials to `/auth/login` and receives a signed **HS256 JWT** (valid for 1 hour).
3. **Gateway Security**: Requests to `/patients/**` at `api-gateway` (`:9090`) must carry `Authorization: Bearer <token>`. `JwtFilter` verifies the token signature and expiration, returning `401 Unauthorized` if missing or invalid.
4. **Load-Balanced Routing**: Validated requests are forwarded via `lb://PATIENT-SERVICE` to `patient-service`, which reads/writes patient data in PostgreSQL.

---

## 🛠️ Tech Stack

| Layer | Technologies Used |
| :--- | :--- |
| **Language & Runtime** | Java 21 |
| **Backend Frameworks** | Spring Boot (`3.5.14` for core services, `4.0.6` for bridge service), Spring Web, Spring WebFlux |
| **Microservices & Routing** | Spring Cloud (`2025.0.0` / `2025.0.2`), Spring Cloud Gateway (WebFlux), Netflix Eureka Server & Client |
| **Security & Auth** | Spring Security, JJWT (`0.11.5` — HS256 JWT generation & validation) |
| **Database & ORM** | PostgreSQL, Spring Data JPA, Hibernate |
| **Desktop Frontend** | JavaFX, CSS (`style.css`), `java.net.http.HttpClient` |
| **Build & Containerization** | Maven & Maven Wrapper (`mvnw`), Lombok (`1.18.38`), Docker (`eclipse-temurin:21-jdk`) |

---

## 📁 Repository Structure

```text
hospital-microservices/
├── README.md
├── .gitignore
├── services/                              # Spring Boot backend services
│   ├── pom.xml                            # Maven aggregator for all 5 services
│   ├── eureka-server/                     # Service registry (port 8761)
│   ├── api-gateway/                       # API Gateway + JWT filter (port 9090)
│   ├── auth-service/                      # Auth endpoints, User JPA & JWT utility (port 8081)
│   ├── patient-service/                   # Patient CRUD REST API & Patient JPA (port 8082)
│   └── hospital-management-system/        # Standalone Spring MVC bridge + Dockerfile (port 8085)
├── clients/
│   └── javafx-desktop/                    # JavaFX Desktop GUI client
│       ├── README.md
│       └── src/
│           ├── Main.java
│           ├── style.css
│           └── META-INF/MANIFEST.MF
└── legacy/                                # Archived standalone Java & JDBC console exercises
    ├── README.md
    └── console-practice/
```

---

## ⚙️ Services Overview

| Service | Directory | Port | Purpose |
| :--- | :--- | :---: | :--- |
| **Eureka Server** | [`services/eureka-server`](services/eureka-server) | `8761` | Service registry & discovery dashboard (`http://localhost:8761`) |
| **Auth Service** | [`services/auth-service`](services/auth-service) | `8081` | Registers users in PostgreSQL and issues JWT tokens on login |
| **Patient Service** | [`services/patient-service`](services/patient-service) | `8082` | Manages `patients` records (`id`, `name`, `age`, `disease`) in PostgreSQL |
| **API Gateway** | [`services/api-gateway`](services/api-gateway) | `9090` | Central gateway enforcing JWT validation on protected routes |
| **HMS Bridge** | [`services/hospital-management-system`](services/hospital-management-system) | `8085` | Optional web bridge (`/api/patients/admit`) with Docker support |

---

## 🚀 Getting Started

### 1. Prerequisites
- **JDK 21** installed (`JAVA_HOME` configured)
- **PostgreSQL** running locally (or accessible via JDBC)
- *(Optional)* **JavaFX SDK 21+** if running the desktop client
- *(Optional)* **Docker** for containerizing `hospital-management-system`

### 2. Configure Database Environment Variables
Both `auth-service` and `patient-service` read their PostgreSQL connection from environment variables:

**PowerShell (Windows):**
```powershell
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/hospital_db"
$env:SPRING_DATASOURCE_USERNAME="postgres"
$env:SPRING_DATASOURCE_PASSWORD="your_password"
```

**Bash (Linux/macOS):**
```bash
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/hospital_db"
export SPRING_DATASOURCE_USERNAME="postgres"
export SPRING_DATASOURCE_PASSWORD="your_password"
```

### 3. Build All Services
From the repository root, use the Maven Wrapper with the aggregator POM:

```powershell
.\services\eureka-server\mvnw.cmd -f .\services\pom.xml clean test-compile
```

### 4. Start Services in Order
Open separate terminals and start each service in the following order:

1. **Eureka Server (`:8761`)**
   ```powershell
   cd services\eureka-server
   .\mvnw.cmd spring-boot:run
   ```
   Verify the registry UI at: `http://localhost:8761`

2. **Auth Service (`:8081`)**
   ```powershell
   cd services\auth-service
   .\mvnw.cmd spring-boot:run
   ```

3. **Patient Service (`:8082`)**
   ```powershell
   cd services\patient-service
   .\mvnw.cmd spring-boot:run
   ```

4. **API Gateway (`:9090`)**
   ```powershell
   cd services\api-gateway
   .\mvnw.cmd spring-boot:run
   ```

5. *(Optional)* **JavaFX Desktop Client**
   See [clients/javafx-desktop/README.md](clients/javafx-desktop/README.md) for IntelliJ / JavaFX SDK run instructions.

6. *(Optional)* **HMS Bridge Service via Docker (`:8085`)**
   ```powershell
   cd services\hospital-management-system
   docker build -t hms-bridge .
   docker run -p 8085:8085 hms-bridge
   ```

---

## 🔌 API Reference & Quick Test

### 1. Login & Get a JWT Token
> **Note:** `AuthController` currently validates the demo credentials `admin` / `admin123` for token generation.

```bash
curl -X POST http://localhost:9090/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

### 2. Register a User
```bash
curl -X POST http://localhost:9090/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"doctor1","password":"secret"}'
```

### 3. Admit (Create) a Patient *(JWT Required)*
```bash
curl -X POST http://localhost:9090/patients \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>" \
  -d '{"name":"Rahul","age":28,"disease":"Fever"}'
```

### 4. List All Patients *(JWT Required)*
```bash
curl -X GET http://localhost:9090/patients \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>"
```

> Calling `/patients` without a valid `Bearer` token returns **HTTP `401 Unauthorized`** from the API Gateway.

---

## 📚 Legacy Archive

The [`legacy/console-practice`](legacy/console-practice) directory preserves early standalone Java OOP, console menu, and direct JDBC learning exercises (`Hospital.java`, `DBConnection.java`, etc.) kept for reference apart from the Spring Boot microservices.

---

## 👤 Author

**Palash Chawre**
