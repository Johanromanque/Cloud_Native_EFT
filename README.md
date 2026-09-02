# Cloud-Native Dispatch Management System

Academic cloud-native backend project developed with Java and Spring Boot as part of my Computer Programming Analyst studies at Duoc UC.

The application manages dispatch guides through REST APIs and integrates cloud services, asynchronous messaging, database persistence, security, containerization, and CI/CD practices.

## Technologies

- Java 17
- Spring Boot
- REST APIs
- Spring Security
- JWT Authentication
- AWS S3
- Docker
- RabbitMQ
- Oracle Database
- Spring Data JPA
- Maven
- GitHub Actions
- Postman

## Main Features

- Create, update, list and delete dispatch guides
- Upload and manage files using AWS services
- Secure API endpoints using JWT authentication
- Process asynchronous events with RabbitMQ
- Store processed messages in Oracle Database
- Dead-letter queue handling for failed messages
- Dockerized application environment
- CI/CD workflow using GitHub Actions

## Architecture

The project follows a cloud-native approach combining:

REST API → Spring Boot → AWS Services → RabbitMQ → Oracle Database

RabbitMQ is used for asynchronous processing, including a main processing queue and an error queue for failed messages.

## Example API Endpoints

```text
POST   /api/guias
PUT    /api/guias/{idGuia}
DELETE /api/guias/{idGuia}
GET    /api/guias
GET    /api/guias/{idGuia}/descargar
POST   /api/guias/{idGuia}/subir-s3
POST   /api/guias/cola/procesar
