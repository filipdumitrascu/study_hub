# StudyHub

A full-stack web application for students to organize their studies — track
subjects, manage tasks, and monitor progress.

### Contributor: Dumitrașcu Filip-Teodor

![StudyHub dashboard](docs/screenshots/dashboard.png)

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | React 18, TypeScript, Material UI, Tailwind CSS, Vite |
| Backend | Spring Boot 3.2, Java 21, Spring Security (JWT) |
| Database | PostgreSQL 16 |
| Migrations | Flyway |
| Email | MailTrap (SMTP sandbox) |
| API Docs | OpenAPI / Swagger UI |
| Containerization | Docker, Docker Compose |

## Architecture

```
React (port 3000)  -->  Spring Boot (port 8090)  -->  PostgreSQL (port 5432)
     frontend                  backend                     database
```

## Features

### Backend
- **6 entities** with JPA/Hibernate: User, UserProfile, Subject, Task, Tag, Feedback
- **All relationship types**: one-to-one, one-to-many, many-to-many
- **JWT Authentication** with role-based access (ADMIN / USER)
- **Full CRUD** on all entities with paginated endpoints
- **Search** functionality with JPQL queries
- **DTOs** for all request/response objects
- **Global error handling** (400, 403, 404, 500)
- **Email notifications** via MailTrap on task completion
- **Flyway migrations** for database versioning
- **Swagger UI** at `/swagger-ui.html`

### Frontend
- **Register / Login** with form validation (yup + react-hook-form)
- **4 navigation pages** beyond the skeleton: Subjects, Tasks, Feedback, Profile
- **2 paginated tables** (Subjects: 6 columns, Tasks: 7 columns)
- **Search** on both tables
- **Add / Edit / Delete** with modal dialogs
- **Delete confirmation** dialog on both tables
- **Feedback form** with select, radio buttons, checkbox, and text area
- **Internationalization** (English / Romanian)
- **Profile management** page

## Getting Started

### Prerequisites
- Docker & Docker Compose

### Run with Docker (recommended)

```bash
docker compose up -d
```

This starts all three services:
- Frontend: http://localhost:3000
- Backend API: http://localhost:8090
- Swagger UI: http://localhost:8090/swagger-ui.html

Default admin credentials: `admin@admin.com` / `admin`

### Run locally (development)

**Database:**
```bash
cd backend
docker compose up -d
```

**Backend:**
```bash
cd backend
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
./mvnw spring-boot:run
```

**Frontend:**
```bash
cd frontend
npm install --legacy-peer-deps
npm run dev
```

## Database Schema

```
users  <--1:1-->  user_profile
users  <--M:N-->  roles        (via user_role)
users  <--M:N-->  subject      (via user_subject)
subject --1:N-->  task
task   <--M:N-->  tag          (via task_tag)
users  --1:N-->   feedback
```

## API Endpoints

| Method | Path | Description | Auth |
|--------|------|-------------|------|
| POST | /api/v1/auth/register | Register new user | Public |
| POST | /api/v1/auth/login | Login, returns JWT | Public |
| GET | /api/subjects | List subjects (paginated) | USER |
| POST | /api/subjects | Create subject | USER |
| PUT | /api/subjects/:id | Update subject | USER |
| DELETE | /api/subjects/:id | Delete subject | USER |
| GET | /api/tasks | List tasks (paginated) | USER |
| POST | /api/tasks | Create task | USER |
| PUT | /api/tasks/:id | Update task | USER |
| DELETE | /api/tasks/:id | Delete task | USER |
| GET | /api/tags | List all tags | USER |
| POST | /api/tags | Create tag | USER |
| POST | /api/feedback | Submit feedback | USER |
| GET | /api/feedback | List feedback (admin) | ADMIN |
| GET | /api/profile | Get own profile | USER |
| PUT | /api/profile | Update own profile | USER |

## Project Structure

```
studyhub/
├── docker-compose.yml
├── README.md
├── backend/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/java/com/studyhub/backend/
│       ├── config/          # Security, OpenAPI, Async, CORS
│       ├── controller/      # REST endpoints
│       ├── entity/          # JPA entities
│       ├── exception/       # Error handling
│       ├── repository/      # JPA repositories with JPQL
│       └── service/         # Business logic + DTOs
└── frontend/
    ├── Dockerfile
    ├── package.json
    └── src/
        ├── application/     # Redux store, state slices
        ├── infrastructure/  # API helper, hooks, utils
        └── presentation/    # Pages, components, layouts, i18n
```
