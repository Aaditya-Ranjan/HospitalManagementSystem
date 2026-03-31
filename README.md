# Hospital Management System

A Spring Boot backend project with JWT Authentication.

## Modules
- **Auth Module**: Register, Login, JWT Token Generation
- **Patient Module**: Full CRUD for Patient Management

## Tech Stack
- Java 21, Spring Boot 3.2.5, Maven
- Spring Security + JWT
- MySQL, Spring Data JPA
- Lombok

## Database
- DB: hospital_db | User: root | Password: bridgelabz

## Quick Start
```bash
mvn spring-boot:run
```

## API Endpoints
### Auth (No token needed)
- POST /api/auth/register
- POST /api/auth/login

### Patients (Bearer token required)
- POST   /api/patients
- GET    /api/patients
- GET    /api/patients/{id}
- PUT    /api/patients/{id}
- DELETE /api/patients/{id}
