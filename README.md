# 🚀 Spring Boot 3 Microservices Platform & Reusable Toolkit

An enterprise-grade, modular, plug-and-play **Microservices Architecture Blueprint** built with **Spring Boot 3.3.4** and **Java 21**. 

Designed as a modular toolkit to serve as the core IAM, security, discovery, routing, and CRUD resource management engine for large enterprise software ecosystems.

---

## 🌟 Key Features

- **Centralized Configuration**: Managed by Spring Cloud Config Server (Port 8888) with native profile resolution.
- **Service Discovery & Registry**: Netflix Eureka Server (Port 8761) for dynamic microservice instance registration.
- **API Gateway & Routing**: Spring Cloud Gateway (Port 8080) with reactive WebFlux CORS filters, request logging, and path rewrites.
- **Identity & Access Management (IAM)**:
  - BCrypt password hashing & user registration.
  - Stateless HMAC SHA-256 JWT Token generation and verification.
  - Role-Based Access Control (`ADMIN`, `USER`).
- **Resource CRUD Engine**: Full RESTful Employee management with Jakarta validation and Spring Data JPA.
- **Database & Migrations**: Dual PostgreSQL 16 instances initialized via Flyway DDL scripts (`V1__init_users.sql`, `V1__init_employees.sql`).
- **Unified API Documentation**: Centralized Swagger OpenAPI UI (Port 8080) aggregating documentation for all microservices in one dashboard.
- **Automated Testing & CI**: Isolated unit and integration test suite configured with in-memory H2 databases for 100% offline test coverage.
- **Containerization**: Multi-stage Dockerfiles and Docker Compose setup for 1-click stack orchestration.

---

## 📐 Microservices Stack

| Service | Port | Technology | Key Responsibility |
| :--- | :--- | :--- | :--- |
| **`config-server`** | `8888` | Spring Cloud Config | Centralized configuration management |
| **`service-registry`** | `8761` | Netflix Eureka Server | Microservice registration & discovery |
| **`api-gateway`** | `8080` | Spring Cloud Gateway | Central entry point, CORS, and routing |
| **`auth-service`** | `8081` | Spring Security & JWT | User registration, login, and JWT issuing |
| **`employee-service`**| `8082` | Spring Data JPA | Employee CRUD REST APIs & business logic |
| **`auth-db`** | `5433` | PostgreSQL 16 | User database instance |
| **`employee-db`** | `5432` | PostgreSQL 16 | Employee database instance |

---

## 🚀 Quick Start

### Prerequisites
- Java 21
- Maven 3.9+
- Docker Desktop

### 1. Run via Docker Compose (All 7 Containers)
```bash
docker compose up --build -d
