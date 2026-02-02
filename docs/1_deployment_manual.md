# Deployment Manual  
## Deploying Multi-Layer Web Applications with Docker

---

## 1. Introduction

This document describes the deployment of a multi-layer web application with Docker and Docker Compose.  
The goal of the deployment is to showcase a professional container-based architecture that separates concerns between the presentation layer, application logic, and data storage.

The implementation follows industry standard practices for security, isolation, reproducibility, and ease of maintenance.

---

## 2. Architecture Overview

The application is implemented using a **three-tier architecture**, consisting of the following layers:

1. **Presentation layer (frontend)**
2. **Application layer (backend/application server)**
3. **Data layer (database)**

An additional **web server (reverse proxy)** is used as the single point of entry to the system.

### 2.1 Architecture diagram (logical)

Client requests follow this flow:

Client → Nginx (reverse proxy) → Frontend / Backend → Database

This design ensures that:
- Internal services are not directly exposed to the host system.
- Each level has a clearly defined responsibility.
- Security and scalability are improved through isolation.

---

## 3. Service description

### 3.1 Web server (Nginx – Reverse proxy)

**Function:**
- Acts as a single entry point for all client requests.
- Routes HTTP requests to the appropriate internal service.
- Prevents direct access to backend services and databases.

**Key responsibilities:**
- Forwards frontend requests (`/`) to the React frontend service.
- Forwards API requests (`/api`) to the Java backend service.

**Security rationale:**
- Only the Nginx service exposes a port to the host system.
- All other services are only accessible through Docker networks.

---

### 3.2 Frontend Service (React)

**Function:**
- Provides the application user interface.
- Handles user interaction and presentation logic.

**Characteristics:**
- Runs in its own Docker container.
- Does not communicate directly with the database.
- Accesses backend functionality only through the reverse proxy.

**Implementation notes:**
- Created using a multi-stage Dockerfile to reduce image size.
- Served as static content through an internal Nginx instance.

---

### 3.3 Backend service (Java application server)

**Function:**
- Implements business logic.
- Exposes REST API endpoints.
- Manages communication with the database.

**Application server components:**
- Java Virtual Machine (JVM)
- Integrated Apache Tomcat server
- Spring Boot framework
- MySQL JDBC driver

**Configuration approach:**
- Database connection details are injected via environment variables.
- No sensitive values are hard-coded in the source code.

---

### 3.4 Database service (MySQL)

**Function:**
- Stores application data persistently.
- Provides relational data storage for the backend service.

**Features:**
- Uses a Docker volume to ensure data persistence.
- Isolated in a private Docker network.
- Not exposed to the host system.

---

## 4. Docker Network Design

Two isolated Docker networks are used:

- `frontend_net`
- `backend_net`

### Network communication rules:
- Nginx is connected to both networks.
- The frontend is only connected to `frontend_net`.
- The backend and MySQL are only connected to `backend_net`.

This design enforces **network-level access control** and prevents unauthorised communication between services.

---

## 5. Orchestration with Docker Compose

Docker Compose is used to orchestrate all services and define:
- Service dependencies.
- Networks.
- Volumes.
- Environment variables.

### Advantages of Docker Compose:
- Reproducible deployments.
- Centralised configuration.
- Simplified service lifecycle management.

---

## 6. Overview of configuration files

### 6.1 docker-compose.yml
Defines all services, networks, volumes, and environment variables necessary to run the application stack.

### 6.2 Nginx configuration
- `nginx/default.conf`
- Defines the reverse proxy rules.
- Routes requests based on the URL path.

### 6.3 Backend configuration
- `application.properties`
- Uses environment variables for database configuration.

---

## 7. Deployment Procedure

### 7.1 Prerequisites
- Docker installed
- Docker Compose installed

### 7.2 Deployment Steps

```bash
docker-compose build
docker-compose up -d
````

<!-- ![docker-compose build](screenshots/1_deployment_manual/img1.png "docker-compose build") -->

These commands:

* Create custom images for the frontend and backend services.
* Start all services in standalone mode.

### 7.3 Verification

* Access the application at: `http://localhost`
* Confirm that the frontend loads correctly.
* Confirm the backend API responses via the `/api` routes.

---

## 8. Service lifecycle management

### Start services

```bash
docker-compose up -d
```

### Stop services

```bash
docker-compose down
```

### Update services

```bash
docker-compose pull
docker-compose up -d --build
```

---

## 9. Summary

This implementation demonstrates a secure, modular, and professional approach to deploying container-based web applications.
The architecture enforces separation of responsibilities, minimises the attack surface, and aligns with real-world DevOps practices.
