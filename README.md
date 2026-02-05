# 🔐 Spring Boot JWT Authentication Project

This is a Spring Boot application that implements **JWT-based authentication and authorization** using Spring Security. It allows users to register, login, and access secured APIs using JSON Web Tokens.

---

## 🚀 Features

- User Registration
- User Login with JWT Token
- Spring Security Integration
- JWT Validation Filter
- Secured REST APIs
- H2 In-Memory Database
- Password Encryption (BCrypt)
- Integration Testing with MockMvc

---

## 🛠️ Technologies Used

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT (JJWT)
- H2 Database
- Maven
- JUnit & MockMvc

---

## 📂 Project Structure
``````
com.example.springsecurityusingjwt
├── config
├── controller
├── entity
├── repository
├── security
└── SpringsecurityusingjwtApplication```


## ⚙️ Configuration


In `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=update

jwt.secret=MySuperSecureJwtSecretKeyForSpringBoot2026!!
jwt.expiration=3600000

