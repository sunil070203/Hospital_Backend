# HMS Microservices Skeleton

This repository contains a production-ready **skeleton** for a Hospital Management System (HMS) using **Spring Boot + Spring Cloud**.

## Modules
- `config-server` (8888)
- `discovery-server` (8761)
- `api-gateway` (8080)
- `auth-service` (9000) – JWT issuing & validation (MariaDB)
- `patient-service` (9001) – CRUD, pagination (MariaDB)
- `doctor-service` (9002) – CRUD, pagination (MariaDB)
- `appointment-service` (9003) – Publishes `appointments.created` (MariaDB + Kafka)
- `billing-service` (9004) – Consumes `appointments.created` (MariaDB + Kafka)
- `notification-service` (9005) – Sends mock SMS/Email (Kafka)
- `records-service` (9006) – Medical records (MongoDB)
- `audit-service` (9007) – Consumes `audit.events` (MongoDB + Kafka)
- `common-lib` – DTOs & event classes

## Quick Start
1. Install **Java 17+**, **Maven**, **Docker**.
2. Run infra with Docker:
   ```bash
   docker compose up -d
   ```
3. Build all modules:
   ```bash
   mvn clean install -DskipTests
   ```
4. Start in order (each in new terminal):
   ```bash
   cd config-server && mvn spring-boot:run
   cd discovery-server && mvn spring-boot:run
   cd auth-service && mvn spring-boot:run
   cd patient-service && mvn spring-boot:run
   cd doctor-service && mvn spring-boot:run
   cd appointment-service && mvn spring-boot:run
   cd billing-service && mvn spring-boot:run
   cd notification-service && mvn spring-boot:run
   cd records-service && mvn spring-boot:run
   cd audit-service && mvn spring-boot:run
   cd api-gateway && mvn spring-boot:run
   ```

## Sample Flow
- Register & login to get token:
  ```bash
  curl -X POST localhost:9000/auth/register -H "Content-Type: application/json" -d '{"username":"alice","password":"pw","role":"PATIENT"}'
  curl -X POST localhost:9000/auth/token -H "Content-Type: application/json" -d '{"username":"alice","password":"pw"}'
  ```
- Create patient:
  ```bash
  curl -H "Authorization: Bearer <TOKEN>" -H "Content-Type: application/json" -d '{"name":"Alice","email":"a@a.com","phone":"999"}' localhost:8080/patients
  ```
- Create appointment (triggers Kafka -> billing + notification):
  ```bash
  curl -H "Authorization: Bearer <TOKEN>" -H "Content-Type: application/json" -d '{"patientId":1,"doctorId":1,"scheduledAt":"2030-01-01T10:00:00"}' localhost:8080/appointments
  ```

## Notes
- **Pagination** uses `org.springframework.data.domain.Sort` (avoid wrong import). Example:
  ```java
  Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
  ```
- Replace DB credentials in `application.yml` for production.
- Add real SMS/Email provider (Twilio/SES) in `notification-service`.
- Add AOP-based audit producers in each service to publish to `audit.events`.
