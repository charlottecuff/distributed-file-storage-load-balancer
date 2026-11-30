# Cloud Load Balancer & Distributed File Storage Simulation

A simulated cloud file-storage platform built with **Java 11, JavaFX, Docker and Docker Compose**. A JavaFX desktop client handles user accounts and file uploads, and a Docker Compose environment provides the "cloud": a load-balancer container, four file-storage containers and a MySQL database.

Originally developed as coursework for the **Systems Software** module (BSc Mathematics and Computer Science, Nottingham Trent University), completed in February 2025. All code in this repository is my own work.

> **Note:** this is university coursework published as a portfolio piece. It is a simulation for learning purposes and is not intended for production use.

---

## Overview

The system models how a cloud service spreads work across servers. The GUI submits file operations, a traffic emulator queues and schedules them across a pool of resources with simulated latency, and files are copied into storage containers. User accounts and file metadata are stored in SQLite locally and in MySQL inside Docker.

### Architecture

```
                 ┌──────────────────────────┐
                 │  JavaFX GUI client       │
                 │  (+ local SQLite DB)     │
                 └──────┬─────────────┬─────┘
                        │ docker cp   │ JDBC
                        │             ▼
                        │      ┌──────────────┐
                        │      │ MySQL 8.0    │
                        │      └──────────────┘
          ┌─────────────┼──────────┬──────────┐
     ┌────▼───┐    ┌────▼───┐ ┌────▼───┐ ┌────▼───┐
     │Storage │    │Storage │ │Storage │ │Storage │
     │   1    │    │   2    │ │   3    │ │   4    │
     └────────┘    └────────┘ └────────┘ └────────┘

     All containers share one Docker bridge network,
     alongside a load-balancer container (port 1234).
```

| Component | Role |
|---|---|
| Load-balancer container | Ubuntu container reserved for the load-balancing service (port 1234) |
| 4 × file-storage containers | SSH-enabled containers that store uploaded files in `/app/uploads` |
| MySQL 8.0 container | Stores `Users`, `Files` (name, MD5 checksum, server location, type) and `Sharing` (file permissions) |
| GUI application + SQLite | JavaFX desktop client; SQLite holds a local copy of the same tables, with sync code to and from MySQL |

---

## Features

### Scheduling / traffic emulation
- `TrafficEmulator` models requests moving through **waiting → processing → ready** queues.
- Tasks are scheduled **first-come, first-served** onto a fixed pool of resources; a task only starts when a resource is free.
- Each task gets a random artificial delay to simulate real-world latency, and progress for each resource can be reported.

### Users and security
- Account registration and login through the JavaFX GUI.
- Passwords are hashed with **PBKDF2WithHmacSHA1** (10,000 iterations) and a salt generated with `SecureRandom`; the password buffer is cleared after hashing.
- Role-based access: admin users get an extra permissions screen.

### Admin users
- Promote standard users to admin.
- Delete users.

### File storage
- Upload a file from the GUI into a storage container (via `docker cp`).
- Database schema for file metadata (MD5 checksums, server location) and per-file sharing permissions.

### Not yet implemented
These were part of the coursework specification but are not complete in this version:
- Spreading uploads across all four storage containers (uploads currently go to storage container 1).
- Download, delete and file sharing from the GUI (the `Sharing` table exists but is not yet used).
- Additional scheduling algorithms (e.g. Round Robin, Priority) and locking a container during an operation.
- MQTT messaging (`MQTTPublisher` is a placeholder).

---

## Security notes

Reviewing my own code with a security mindset, these are the issues I would fix first:

- **Command injection risk:** `FileHandler` builds a shell command by concatenating the user-selected file path into a `powershell.exe` string, so a crafted filename could inject extra commands. The fix is to pass arguments as a list to `ProcessBuilder` with no shell, or to use a Docker client library.
- **Single shared salt:** one salt is generated and reused for every user. A unique random salt per user, stored alongside the hash, would stop identical passwords producing identical hashes. I would also move to PBKDF2WithHmacSHA256 with a higher iteration count, or Argon2/bcrypt.
- **Hardcoded credentials:** the MySQL passwords in `docker-compose.yaml` and the Java code are local development defaults. A real deployment would load them from environment variables or a secrets manager.
- **Exposed ports:** MySQL (3306) and SSH ports are published to the host, which is fine for a lab but should be restricted outside one.

---

## Tech stack

- **Java 11** and **JavaFX 13** for the GUI client, built with **Maven**
- **Docker** and **Docker Compose** to run the simulated cloud
- **MySQL 8.0** (MySQL Connector/J 8.0.33) for the shared database
- **SQLite** (sqlite-jdbc 3.40) for the local database
- Developed in **NetBeans**

---

## Getting started

### Prerequisites
- Docker and Docker Compose
- JDK 11+ and Maven
- Windows: the upload feature currently calls `powershell.exe`

### Run the infrastructure
```bash
git clone https://github.com/charlottecuff/distributed-file-storage-load-balancer.git
cd distributed-file-storage-load-balancer/system-software
docker compose up -d
```

### Run the GUI
```bash
cd ../cwk/JavaFXApplication1
mvn clean javafx:run
```

---

## What I learned

- How schedulers move work through waiting, processing and ready queues, and how a fixed pool of resources limits throughput.
- Building and networking a multi-container system with Docker Compose.
- Storing passwords with salted PBKDF2 hashing, and where that implementation could be stronger.
- Designing a role-based system with user and admin permissions.
- Keeping two databases (SQLite and MySQL) in step.

---

## Project structure

```
.
├── cwk/JavaFXApplication1/        # JavaFX client (Maven project)
│   ├── pom.xml
│   └── src/main/
│       ├── java/.../javafxapplication1/
│       │   ├── *Controller.java   # GUI screens (login, register, files, admin)
│       │   ├── DB.java, SQLiteDB.java, MySQLContainer.java, DatabaseSync.java
│       │   ├── TrafficEmulator.java, Task.java
│       │   └── FileHandler.java, FileToDocker.java
│       └── resources/             # FXML layouts
└── system-software/
    └── docker-compose.yaml        # MySQL, load balancer, 4 file servers
```

---

## Author

**Charlotte Cuff**, BSc Mathematics and Computer Science, Nottingham Trent University
[Portfolio](https://charlottecuff.github.io) · [LinkedIn](https://www.linkedin.com/in/charlotte-a-cuff)
