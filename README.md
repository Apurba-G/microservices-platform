# 🚀 Spring Boot Microservices Architecture Toolkit

An enterprise-grade, modular, plug-and-play **Microservices Architecture Blueprint** featuring Centralized Configuration, Service Discovery, API Gateway, IAM/JWT Security, PostgreSQL databases, and Flyway SQL migrations.

---

## 📐 1. Architecture Overview

```mermaid
architecture-beta
    group client_zone[Client Layer]
    service client[Web App / Mobile App / Swagger UI] in client_zone

    group gateway_zone[API Gateway Layer]
    service gateway[api-gateway (Port 8080)] in gateway_zone

    group config_zone[Centralized Config]
    service configserver[config-server (Port 8888)] in config_zone

    group registry_zone[Service Discovery]
    service registry[service-registry (Eureka: Port 8761)] in registry_zone

    group backend_zone[Core Microservices]
    service authservice[auth-service (Port 8081)] in backend_zone
    service employeeservice[employee-service (Port 8082)] in backend_zone

    group db_zone[Databases]
    service authdb[(PostgreSQL auth_db: 5433)] in db_zone
    service employeedb[(PostgreSQL employee_db: 5432)] in db_zone

    client --|Route /api/v1/auth/**|--> gateway
    client --|Route /api/v1/employees/**|--> gateway
    gateway --|Fetch Config|--> configserver
    gateway --|Register & Discover|--> registry
    authservice --|Register & Discover|--> registry
    employeeservice --|Register & Discover|--> registry
    authservice --> authdb
    employeeservice --> employeedb
```

---

## 🗄️ 2. Database ERD Diagram

```mermaid
erDiagram
    USERS {
        BIGINT id PK
        VARCHAR_50 username UK
        VARCHAR_100 email UK
        VARCHAR_255 password
        VARCHAR_20 role
        BOOLEAN enabled
        TIMESTAMP created_at
        TIMESTAMP updated_at
    }

    EMPLOYEES {
        BIGINT id PK
        VARCHAR_50 first_name
        VARCHAR_50 last_name
        VARCHAR_100 email UK
        VARCHAR_20 phone
        VARCHAR_50 department
        VARCHAR_50 position
        DECIMAL_10_2 salary
        DATE hire_date
        BOOLEAN active
        TIMESTAMP created_at
        TIMESTAMP updated_at
    }

    USERS ||--o{ EMPLOYEES : "authenticates & manages"
```

---

## 🛠️ 3. Quick Start & Execution

### Option A: Docker Compose (All 7 Containers)
```bash
docker compose up --build -d
```

### Option B: Local Maven Build & Test
```bash
mvn clean test
```

---

## 🌐 4. API Endpoints Reference

### API Gateway Entry Point: `http://localhost:8080`

| Endpoint | Method | Security | Description |
| :--- | :--- | :--- | :--- |
| `/api/v1/auth/register` | `POST` | Public | Register new user account |
| `/api/v1/auth/login` | `POST` | Public | Authenticate user & issue JWT |
| `/api/v1/employees` | `POST` | Bearer JWT | Create employee record |
| `/api/v1/employees` | `GET` | Bearer JWT | Retrieve all employees |
| `/api/v1/employees/{id}` | `GET` | Bearer JWT | Get employee by ID |
| `/api/v1/employees/{id}` | `PUT` | Bearer JWT | Update employee by ID |
| `/api/v1/employees/{id}` | `DELETE` | Bearer JWT | Delete employee by ID |

---

## 📊 5. Infrastructure Ports Matrix

- **API Gateway**: `http://localhost:8080`
- **Eureka Service Registry**: `http://localhost:8761`
- **Config Server**: `http://localhost:8888`
- **Auth Service**: `http://localhost:8081`
- **Employee Service**: `http://localhost:8082`
- **Auth PostgreSQL DB**: `localhost:5433`
- **Employee PostgreSQL DB**: `localhost:5432`
