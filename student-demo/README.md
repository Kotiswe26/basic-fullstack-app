# Scholarly — Student Application

Production-ready student management demo built with **Spring Boot 3 (JDK 17)**, **Gradle**, **MySQL**, **Angular 17**, and **Tailwind CSS**.

## Features

- Add, edit, delete, and search students
- Subject-level marks with live percentage and letter-grade calculation
- Paginated roster API with validation and conflict handling
- Sample seed data (8 students)
- Docker Compose MySQL for local production-like runs
- H2 `local` profile for API-only development without Docker

### Grade scale

| Percentage | Grade | Label |
|---|---|---|
| 90–100 | A+ | Outstanding |
| 80–89 | A | Excellent |
| 70–79 | B+ | Very Good |
| 60–69 | B | Good |
| 50–59 | C | Satisfactory |
| 40–49 | D | Pass |
| &lt; 40 | F | Fail |

## Architecture (SOLID / DRY / YAGNI)

- **Controller** → thin HTTP adapter
- **Service** → business rules (uniqueness, mark validation)
- **AcademicSummaryCalculator / GradeScale** → single responsibility for grading
- **Mapper** → entity ↔ DTO conversion (no duplicated mapping logic)
- **Repository** → persistence only
- Frontend mirrors grade math for instant preview without extra endpoints

## Prerequisites

- JDK 17+
- Node.js 18+ (20/22 recommended)
- Docker Desktop (for MySQL)
- npm

## Quick start

### 1. Start MySQL

```bash
docker compose up -d
```

### 2. Run the API

From the **repo root**:

```bash
.\gradlew.bat bootRun
```

Or from the backend module:

```bash
cd backend
.\gradlew.bat bootRun
```

API: `http://localhost:8080/api/v1/students`  
Health: `http://localhost:8080/actuator/health`

Without Docker (in-memory H2):

```bash
.\gradlew.bat :backend:bootRun --args="--spring.profiles.active=local"
```

### 3. Run the UI

```bash
cd frontend
npm install
npm start
```

UI: `http://localhost:4200`

`npm start` uses the Angular proxy so browser calls to `/api` reach the backend.

## API overview

| Method | Path | Description |
|---|---|---|
| GET | `/api/v1/students?q=&page=0&size=10` | Search / list |
| GET | `/api/v1/students/{id}` | Get one |
| POST | `/api/v1/students` | Create |
| PUT | `/api/v1/students/{id}` | Update |
| DELETE | `/api/v1/students/{id}` | Delete |

## Project layout

```
student-demo/
├── backend/                 Spring Boot + Gradle
├── frontend/                Angular 17 + Tailwind
├── docker-compose.yml       MySQL 8
└── README.md
```

## Default MySQL credentials

- Database: `studentdb`
- User: `student`
- Password: `student123`
- Port: `3306`

Override with env vars: `MYSQL_HOST`, `MYSQL_PORT`, `MYSQL_DATABASE`, `MYSQL_USER`, `MYSQL_PASSWORD`.

## Tests

```bash
cd backend
.\gradlew.bat test
```
