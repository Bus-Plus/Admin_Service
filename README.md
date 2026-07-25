# 👨‍💼 Admin Service

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-success?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-8-blue?style=for-the-badge)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?style=for-the-badge)

---

# 📖 Overview

The Admin Service is responsible for managing administrative operations within the BusTrackPlus platform.

It provides APIs for managing users, bus passes, pass types, renewal requests, bus route information, and conductor registration. The service communicates with other microservices and Firebase to maintain the overall transport system.

---

# ✨ Features

- User Management
- Bus Pass Management
- Pass Type Management
- Renewal Request Approval & Rejection
- Conductor Registration
- Bus Route Information
- Firebase Integration
- JWT Authentication
- Docker Support

---

# 🏗️ Architecture

```mermaid
flowchart LR

    Admin --> AdminService

    AdminService --> MySQL[(Database)]

    AdminService --> Firebase[(Firestore)]

    AdminService --> AuthService
```

---

# 🛠️ Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Authentication |
| Spring Data JPA | Database Access |
| MySQL | Database |
| Firebase Firestore | Bus Route Data |
| Docker | Containerization |

---

# 📂 Project Structure

```text
src
├── config
├── controller
├── dto
├── model
├── repository
├── security
└── service
```

---

# 📡 API Endpoints

## Authentication

| Method | Endpoint |
|---------|----------|
| GET | /auth/validate |

---

## Users

| Method | Endpoint |
|---------|----------|
| GET | /users/{id} |
| GET | /users/userid/{userId} |
| POST | /users/conductors |

---

## Bus Passes

| Method | Endpoint |
|---------|----------|
| GET | /passes/{id} |
| PUT | /passes/{id} |
| POST | /passes/{id}/renew |
| DELETE | /passes/{id} |

---

## Pass Types

| Method | Endpoint |
|---------|----------|
| GET | /passtype/{id} |

---

## Renewal Requests

| Method | Endpoint |
|---------|----------|
| GET | /renew-requests/{id} |
| POST | /renew-requests/{id}/approve |
| POST | /renew-requests/{id}/reject |

---

## Bus Routes

| Method | Endpoint |
|---------|----------|
| GET | /buss/ping |
| GET | /buss/firebase |
| GET | /buss/bus-numbers |
| GET | /buss/bus-numbers/{busNumber}/stops |

---

# 🐳 Docker

The Admin Service runs as part of the **BusTrackPlus Infrastructure** using Docker Compose.

**Default Port**

```
8082
```

---

# 🚀 Running the Project

Clone the repository.

```bash
git clone <repository-url>
```

Build the project.

```bash
mvn clean install
```

Run locally.

```bash
mvn spring-boot:run
```

Or run using Docker.

```bash
docker compose up --build
```

---

# 🚀 Future Improvements

- Admin Dashboard Analytics
- System Audit Logs
- Role & Permission Management
- Passenger Search & Filtering
- Route Management
- Report Generation
- Email Notifications

---

# 📄 License

This project is intended for educational and portfolio purposes.

Copyright © 2026 Rishi Panneerselvam.