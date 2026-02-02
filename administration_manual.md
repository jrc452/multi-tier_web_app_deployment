# Administration Manual  
## Multi-tier Dockerised web application

---

## 1. Introduction

This document describes the administrative procedures for managing, protecting, and maintaining the deployed multi-tier application.

It focuses on operational tasks rather than development activities.

---

## 2. Service Management

### 2.1 Monitoring Running Services

```bash
docker-compose ps
````

This command displays the status of all running containers and verifies correct orchestration.

---

### 2.2 Viewing logs

```bash
docker-compose logs nginx
docker-compose logs backend
docker-compose logs mysql
```

Log inspection is used to:

* Diagnose startup issues
* Validate service communication
* Confirm request routing through the reverse proxy

---

## 3. Security considerations

### 3.1 Port exposure

* Only port `80` is exposed to the host.
* Backend and database ports are not accessible from the outside.

**Security advantage:**
Reduces the attack surface and prevents direct access to sensitive services.

---

### 3.2 Environment variables

Sensitive data, such as database passwords, is stored using environment variables.

**Advantages:**

* No secrets in the source code.
* Easier credential rotation.
* Alignment with security best practices.

---

### 3.3 Container User Permissions

* Backend and frontend containers run as non-root users.
* Reduces the potential impact of container compromise.

---

## 4. Data persistence and backup

### 4.1 Persistent storage

The MySQL service uses a Docker volume to store data:

* Ensures that data is preserved after container restarts.
* Separates the data lifecycle from the container lifecycle.

---

### 4.2 Backup recommendation

Regular backups should be performed using:

```bash
docker exec mysql-db mysqldump appdb > backup.sql
```

---

## 5. Scalability and maintenance

### 5.1 Horizontal scaling

* Frontend and backend services can be scaled independently.
* Nginx can distribute traffic across multiple backend instances.

Example:

```bash
docker-compose up -d --scale backend=2
```

---

### 5.2 Image maintenance

* Official base images are used.
* Image versions are explicitly defined.
* Regular updates are recommended to fix security vulnerabilities.

---

## 6. Testing and validation

### 6.1 Functional testing

* Access the frontend through the browser.
* Verify the backend API endpoints through the reverse proxy.

---

### 6.2 Connectivity testing

```bash
docker exec java-backend ping mysql
```

Confirm connectivity between the backend and the database.

---

### 6.3 Basic load testing

```bash
ab -n 100 -c 10 http://localhost/
```

Used to validate basic performance under simultaneous requests.

---

### 6.4 Log validation

Application and server logs are reviewed to confirm:

* Correct routing of requests.
* Access to the database.
* Absence of runtime errors.

---

## 7. Conclusion

The implemented system is secure, easy to maintain, and complies with professional operating standards.
Administrative procedures support reliability, scalability, and ease of long-term maintenance.
