# APEX-CMS: Customer Management Microservice

> **GitHub Repository About Description:**
> *Customer Relationship Management (CRM) Microservice for APEX-CMS, backed by Spring Boot, Spring Data JPA, and PostgreSQL.*

---

## 👨‍🎓 Student & Submission Information

| Field | Details |
| :--- | :--- |
| **Student Name** | Kalana Maduranaga |
| **Student Number** | 241711018 |
| **GCP Project ID** | `apex-cms-506311` |
| **Service Name** | `customer-service` |
| **Eureka ID** | `CUSTOMER-SERVICE` |
| **Port** | `0` (Dynamic / Ephemeral assigned by Spring Boot) |

---

## 📖 Service Overview

The **Customer Service** manages the lifecycle of customer records for the APEX-CMS dealership platform. It provides RESTful endpoints to create, retrieve, update, and delete customer profiles with input validation and automated database schema management.

---

## 🗄️ REST API Endpoints

| Method | Endpoint | Request Body | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/customers` | JSON (`name`, `address`, `phone`, `email`) | Register new customer |
| `GET` | `/api/v1/customers` | None | List all registered customers |
| `GET` | `/api/v1/customers/{id}` | None | Get specific customer by ID |
| `PUT` | `/api/v1/customers/{id}` | JSON (`name`, `address`, `phone`, `email`) | Update existing customer |
| `DELETE`| `/api/v1/customers/{id}` | None | Delete customer record |

---

## 🧰 Technology Stack

- **Java Version:** Java 25 / OpenJDK 21
- **Framework:** Spring Boot 4.1.0, Spring Web MVC
- **Database & ORM:** PostgreSQL / Google Cloud SQL, Spring Data JPA, Hibernate
- **DTO Mapping:** MapStruct 1.6.3
- **Boilerplate Reduction:** Project Lombok
- **Discovery & Config:** Spring Cloud Eureka Client, Spring Cloud Config Client

---

## 🚀 Setup & Local Execution

### Prerequisites
- PostgreSQL running locally on `localhost:5432` with database `car_customer` (or configured in `config-server`)
- Config Server and Service Registry running

```bash
mvn clean compile
mvn spring-boot:run
```\n