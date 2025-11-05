# Yorbis App

## 🚀 Overview
Yorbis is a multi-module Spring Boot 3.x application with modular separation for entities, DTOs, repositories, services, and APIs.

## 📂 Modules
- `yorbis-entity` → JPA Entities
- `yorbis-dto` → Data Transfer Objects
- `yorbis-repository` → Spring Data repositories
- `yorbis-service` → Business services
- `yorbis-api` → REST controllers & API docs
- `yorbis-starter` → Application entry point

## 🛠️ Setup

### Prerequisites
- Java 17+
- Maven 3.9+
- MySQL & Redis

### Run Locally
```bash
mvn clean install
cd yorbis-starter
mvn spring-boot:run
```

### Profiles
- `dev` → Local development
- `staging` → Staging environment
- `prod` → Production environment

### Swagger
Visit: http://localhost:8080/swagger-ui.html
