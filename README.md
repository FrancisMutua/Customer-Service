# 📇 Customer Service - Banking Platform Microservice

This service is a part of a microservices-based banking platform. The **Customer Service** manages customer biodata and supports full CRUD operations with advanced filtering capabilities.

---

## 📌 Features

- Create, Read, Update, Delete (CRUD) customer records
- Paginated retrieval of customer data
- Full-text search on customer name
- Filter by date created range
- UUID-based customer IDs
- Timestamp tracking for `createdAt`
- Designed for PostgreSQL with JPA and Spring Boot

---

## ⚙️ Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- JUnit 5

---

## 📁 Project Structure

```text
src/main/java/com/bank/customer/
├── controller/
│   └── CustomerController.java
├── entity/
│   └── Customer.java
├── repo/
│   └── CustomerRepository.java
└── specification/
    └── CustomerSpecifications.java
