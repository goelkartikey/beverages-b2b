# 🧃 Beverages B2B Platform

A wholesale beverages ordering platform built with Spring Boot 4.

## 🚀 Features
- JWT Authentication with Spring Security 7
- Product catalog with search and category filter
- Shopping cart with session management
- Bulk order placement with @Transactional stock management
- Admin dashboard with pagination
- Order invoice generation
- Role-based access control (ADMIN / BUYER)

## 🛠️ Tech Stack
- Java 17, Spring Boot 4
- Spring Security 7 + JWT
- Spring Data JPA + Hibernate + MySQL
- Thymeleaf + Bootstrap 5
- Docker + Docker Compose
- Spring Actuator

## ⚙️ Setup
1. Clone the repo
2. Create MySQL database: `CREATE DATABASE beverages_db;`
3. Update `application.properties` with your DB credentials
4. Run: `./mvnw spring-boot:run`
5. Visit: `http://localhost:8080`

## 🐳 Docker
```bash
docker-compose up --build
```
