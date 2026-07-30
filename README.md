# Scholarly — Local Setup Guide

Student management application with **Spring Boot (JDK 17)**, **Gradle**, **MySQL**, **Angular 17**, and **Tailwind CSS**.

This guide covers everything you need to install and run the app on a local Windows machine.

---

## Table of contents

1. [Prerequisites (tools to install)](#1-prerequisites-tools-to-install)
2. [Verify installations](#2-verify-installations)
3. [Project structure](#3-project-structure)
4. [Database setup (MySQL)](#4-database-setup-mysql)
5. [Backend setup](#5-backend-setup)
6. [Frontend setup](#6-frontend-setup)
7. [Run the full stack](#7-run-the-full-stack)
8. [Optional: run API without Docker (H2)](#8-optional-run-api-without-docker-h2)
9. [Useful URLs](#9-useful-urls)
10. [API overview](#10-api-overview)
11. [Grade scale](#11-grade-scale)
12. [Troubleshooting](#12-troubleshooting)

---

## 1. Prerequisites (tools to install)

Install the following tools before starting.

### Backend tools

| Tool | Version | Purpose | Download |
|------|---------|---------|----------|
| **JDK** | **17** (LTS) | Compile and run Spring Boot | [Oracle JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) or [Eclipse Temurin 17](https://adoptium.net/temurin/releases/?version=17) |
| **Gradle** | **8.7+** (optional) | Build tool — project includes Gradle Wrapper, so a global install is not required | [Gradle](https://gradle.org/install/) |
| **Docker Desktop** | Latest | Runs MySQL in a container | [Docker Desktop for Windows](https://www.docker.com/products/docker-desktop/) |
| **MySQL** | **8.0** (optional if using Docker) | Database — skip if you use Docker Compose | [MySQL Community Server](https://dev.mysql.com/downloads/mysql/) |

### Frontend tools

| Tool | Version | Purpose | Download |
|------|---------|---------|----------|
| **Node.js** | **18.x or 20.x LTS** (22+ also fine) | Runs Angular toolchain | [Node.js LTS](https://nodejs.org/) |
| **npm** | Comes with Node.js | Installs frontend packages | Included with Node |

### Recommended IDE / extras

| Tool | Purpose | Download |
|------|---------|----------|
| **Cursor** / **VS Code** | Edit backend + frontend | [Cursor](https://cursor.com/) / [VS Code](https://code.visualstudio.com/) |
| **Git** | Clone / version control | [Git for Windows](https://git-scm.com/download/win) |
| **Postman** or browser | Test REST APIs (optional) | [Postman](https://www.postman.com/downloads/) |

> **Note:** Angular CLI is not required globally. The project uses the local CLI via `npx` / `npm start`.

---

## 2. Verify installations

Open **PowerShell** or **Command Prompt** and run:

```bash
java -version
node -v
npm -v
docker --version
docker compose version
```

Expected roughly:

```text
java version "17.x.x"
v18.x.x  (or v20 / v22)
10.x.x   (npm)
Docker version 2x.x.x
Docker Compose version v2.x.x
```

Set `JAVA_HOME` to your JDK 17 folder if `java -version` fails or points to another JDK.

**Windows example:**

```powershell
setx JAVA_HOME "C:\Program Files\Java\jdk-17"
setx PATH "%JAVA_HOME%\bin;%PATH%"
```

Restart the terminal after changing environment variables.

---

## 3. Project structure

```text
student-demo/
├── backend/                 # Spring Boot + Gradle API
├── frontend/                # Angular 17 + Tailwind UI
├── docker-compose.yml       # MySQL 8 container
├── settings.gradle          # Root Gradle multi-project
├── build.gradle
├── gradlew.bat              # Windows Gradle wrapper
└── README.md
```

---

## 4. Database setup (MySQL)

### Option A — Docker Compose (recommended)

From the **project root** (`student-demo`):

```bash
docker compose up -d
```

This starts MySQL with:

| Setting | Value |
|---------|-------|
| Host | `localhost` |
| Port | `3306` |
| Database | `studentdb` |
| User | `student` |
| Password | `student123` |
| Root password | `root123` |

Check container health:

```bash
docker ps
docker compose logs mysql
```

Stop MySQL later:

```bash
docker compose down
```

### Option B — Local MySQL install

1. Install MySQL 8.
2. Create database and user:

```sql
CREATE DATABASE studentdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'student'@'%' IDENTIFIED BY 'student123';
GRANT ALL PRIVILEGES ON studentdb.* TO 'student'@'%';
FLUSH PRIVILEGES;
```

3. Match credentials in `backend/src/main/resources/application.yml` (profile `docker`) or override with env vars:

| Env var | Default |
|---------|---------|
| `MYSQL_HOST` | `localhost` |
| `MYSQL_PORT` | `3306` |
| `MYSQL_DATABASE` | `studentdb` |
| `MYSQL_USER` | `student` |
| `MYSQL_PASSWORD` | `student123` |

---

## 5. Backend setup

### Stack

- Spring Boot **3.2.x**
- JDK **17**
- Gradle **8.7** (via wrapper)
- Spring Data JPA + Validation + Actuator
- MySQL connector (H2 available for local profile)

### First-time / every time

1. Ensure MySQL is running (step 4).
2. From the **project root**:

```bash
cd C:\D-drive\student-demo
.\gradlew.bat bootRun
```

Or from the backend module:

```bash
cd C:\D-drive\student-demo\backend
.\gradlew.bat bootRun
```

Default profile is `docker` (connects to MySQL). On success you should see Tomcat on port **8080**.

### Useful backend commands

```bash
# Build
.\gradlew.bat :backend:build

# Run tests
.\gradlew.bat :backend:test

# Run API
.\gradlew.bat bootRun
```

Sample students are seeded automatically on first startup (8 records with marks and grades).

---

## 6. Frontend setup

### Stack

- Angular **17**
- TypeScript
- Tailwind CSS **3**
- RxJS / standalone components

### First-time install

```bash
cd C:\D-drive\student-demo\frontend
npm install
```

### Start the UI

```bash
npm start
```

This runs:

```text
ng serve --proxy-config proxy.conf.json
```

The proxy forwards `/api` calls to `http://localhost:8080`, so the UI and API work together without CORS issues in the browser.

Open: **http://localhost:4200**

### Useful frontend commands

```bash
npm start                 # Dev server (port 4200)
npm run build             # Production build → dist/student-ui
npx ng build --configuration=development
```

---

## 7. Run the full stack

Use **three terminals** (or keep Docker running in the background).

### Terminal 1 — MySQL

```bash
cd C:\D-drive\student-demo
docker compose up -d
```

### Terminal 2 — Backend

```bash
cd C:\D-drive\student-demo
.\gradlew.bat bootRun
```

Wait until you see something like: `Started StudentDemoApplication`.

### Terminal 3 — Frontend

```bash
cd C:\D-drive\student-demo\frontend
npm install
npm start
```

Then open **http://localhost:4200**.

---

## 8. Optional: run API without Docker (H2)

If you do not want MySQL for a quick API smoke test:

```bash
cd C:\D-drive\student-demo
.\gradlew.bat :backend:bootRun --args="--spring.profiles.active=local"
```

- Uses in-memory **H2**
- Data resets when the process stops
- H2 console: `http://localhost:8080/h2-console`  
  JDBC URL: `jdbc:h2:mem:studentdb`

---

## 9. Useful URLs

| What | URL |
|------|-----|
| Frontend UI | http://localhost:4200 |
| Students API | http://localhost:8080/api/v1/students |
| Health check | http://localhost:8080/actuator/health |
| H2 console (local profile only) | http://localhost:8080/h2-console |

---

## 10. API overview

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/v1/students?q=&page=0&size=10` | Search / list (paginated) |
| `GET` | `/api/v1/students/{id}` | Get one student |
| `POST` | `/api/v1/students` | Create student |
| `PUT` | `/api/v1/students/{id}` | Update student |
| `DELETE` | `/api/v1/students/{id}` | Delete student |

Example search:

```bash
curl "http://localhost:8080/api/v1/students?q=Aanya"
```

---

## 11. Grade scale

Marks are totaled across subjects → percentage → letter grade.

| Percentage | Grade | Label |
|------------|-------|-------|
| 90–100 | A+ | Outstanding |
| 80–89 | A | Excellent |
| 70–79 | B+ | Very Good |
| 60–69 | B | Good |
| 50–59 | C | Satisfactory |
| 40–49 | D | Pass |
| &lt; 40 | F | Fail |

---

## 12. Troubleshooting

### `Directory does not contain a Gradle build`

Run Gradle from the **project root** (`student-demo`) or from `backend/`:

```bash
cd C:\D-drive\student-demo
.\gradlew.bat bootRun
```

Do **not** run a random system `gradle` command in an empty folder.

### Backend cannot connect to MySQL

1. Confirm Docker is running: `docker ps`
2. Wait for MySQL healthy (first start can take ~30–60s)
3. Check port 3306 is free
4. Confirm credentials match `application.yml`

### Port 8080 or 4200 already in use

Stop the other process, or change ports:

```bash
# Backend
.\gradlew.bat bootRun --args="--server.port=8081"

# Frontend
npx ng serve --port 4300 --proxy-config proxy.conf.json
```

If you change the API port, update `frontend/proxy.conf.json` accordingly.

### Frontend shows API errors / empty roster

1. Backend must be running first
2. Use `npm start` (includes proxy) — do not open a static build without a proxy/API
3. Check browser Network tab for `/api/v1/students`

### `java` / wrong JDK version

```bash
java -version
```

Must be **17**. If another version is default, fix `JAVA_HOME`.

### `npm install` fails

```bash
node -v
npm cache clean --force
cd frontend
npm install
```

Use Node 18+ LTS.

### Angular / Tailwind build issues

```bash
cd frontend
rmdir /s /q node_modules
del package-lock.json
npm install
npm start
```

---

## Features checklist

- Add / edit / delete students
- Search by name, email, or student code
- Subject marks with live percentage + grade preview
- Paginated roster
- Sample seed data on first boot
- Validation, conflict handling, and structured API errors

---

## Architecture notes

- **SOLID / DRY / YAGNI** layered backend: Controller → Service → Repository
- Grade calculation isolated in `AcademicSummaryCalculator` + `GradeScale`
- Frontend mirrors grade math for instant form preview
- Docker Compose for production-like MySQL locally
