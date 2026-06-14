# DriveStack Backend

DriveStack Backend is a secure file storage and streaming system built with **Spring Boot, JPA/Hibernate, MySQL, and REST APIs**.

It provides high-performance file upload and download capabilities along with metadata management, validation, and a decoupled architecture that separates physical storage from database persistence.

---

## 🚀 Key Features

- **File Streaming API**: High-throughput upload and download using Spring Multipart support.
- **Metadata Management**: Stores file metadata in a relational database while separating physical storage.
- **Database Integration**: Built using Spring Data JPA with MySQL for persistence.
- **Database Migration**: Flyway-based version-controlled schema evolution.
- **Input Validation**: MIME-type checks, file size restrictions, and request validation.
- **Global Exception Handling**: Centralized error handling for consistent API responses.
- **Clean Layered Architecture**: Separation into Controller, Service, Repository, DTO layers.
- **Scalable Design**: Decoupled storage logic for future cloud integration (e.g., S3).

---

## 🛠 Technologies Used

- Java 25
- Spring Boot 4.0.0
    - Spring WebMVC
    - Spring Data JPA
- MySQL (Database)
- Flyway (Database Migration)
- Lombok (Boilerplate reduction)
- Maven (Build tool)

---

## 📂 Project Structure

The source code is organized under `com.example.drivestack`:

- `config` → Application configuration (cache, beans, etc.)
- `controller` → REST APIs for file operations
- `dto` → Data Transfer Objects for API communication
- `model` → JPA entities representing file metadata
- `repository` → Database access layer
- `service` → Business logic (file processing, storage handling)
- `exception` → Global exception handling and custom exceptions

---

## 📋 Prerequisites

Ensure you have installed:

- Java Development Kit (JDK) 25
- MySQL (local or remote instance)
- Maven (optional, Maven wrapper included)

---

## ⚙️ Setup & Configuration

### 1. Create Database

```sql
CREATE DATABASE drivestack_db;
Application Configuration

Update src/main/resources/application.yaml:

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/drivestack_db
    username: root
    password: root

Flyway will automatically apply migrations located in:

src/main/resources/db/migration

# Running the Application
1. Using Maven
mvn spring-boot:run
2. Using Maven Wrapper
./mvnw spring-boot:run
3. From IDE

Run DriveStackApplication.java directly.

# Testing
mvn test