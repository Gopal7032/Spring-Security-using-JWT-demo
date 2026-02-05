# Spring Security JWT Demo

This project is a Spring Boot application that demonstrates authentication and authorization using **JSON Web Tokens (JWT)** with **Spring Security**.

---

 Features

- User Registration
- User Login with JWT Token
- Spring Security Integration
- JWT Validation Filter
- Secured REST APIs
- H2 In-Memory Database
- Password Encryption using BCrypt
- Integration Testing with MockMvc

---

 Technologies Used

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT (JJWT)
- H2 Database
- Maven
- JUnit & MockMvc

---

Project Structure
com.example.springsecurityusingjwt
├── config
├── controller
├── entity
├── repository
├── security
└── SpringsecurityusingjwtApplication

---

## ⚙️ Configuration

Update `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=update

jwt.secret=MySuperSecureJwtSecretKeyForSpringBoot2026!!
jwt.expiration=3600000
---
