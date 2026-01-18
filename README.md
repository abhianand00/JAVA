# Certificate Generator

A Spring Boot application for generating certificates.

## Description
This project produces certificates based on user input. It uses Spring Boot with JPA, Thymeleaf, and an H2 database.

## Project Structure
```
```
src
└── main
    ├── java
    │   └── com
    │       └── example
    │           └── certificate
    │               ├── controller      # Web Controllers
    │               ├── model           # Data Models
    │               ├── repository      # Database Repositories
    │               └── CertificateApplication.java
    └── resources
        ├── static
        │   └── css                 # Stylesheets
        ├── templates               # Thymeleaf Templates
        │   ├── certificate.html
        │   └── index.html
        └── application.properties  # Configuration
```

## Prerequisites
- **Java**: JDK 25
- **Maven**: 3.9.x (Local version `apache-maven-3.9.6` provided if needed)

## How to Run
You can run the application using the local Maven distribution or the built JAR.

### Using Local Maven
```bash
./apache-maven-3.9.6/bin/mvn spring-boot:run
```

### Using JAR (after build)
```bash
java -jar target/certificate-generator-0.0.1-SNAPSHOT.jar
```

## Build
To build the project without running tests (to avoid file locking issues):
```bash
./apache-maven-3.9.6/bin/mvn package -DskipTests
```
