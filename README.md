# GMPP — Gestion de Maintenance Préventive et Prédictive

A full-stack web application for managing industrial maintenance operations, interventions, machines, and reporting.

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | React 18, Vite, Tailwind CSS |
| Backend | Spring Boot 3, Java 17 |
| Database | PostgreSQL 16 |
| Auth | Keycloak 23 (OAuth2 / JWT) |
| Containerization | Docker, Docker Compose |

---

## Project Structure

```
GL/
├── GL_Front/          # React frontend
├── GL_Back/           # Spring Boot backend
├── docker-compose.yml # Postgres + Keycloak containers
└── .gitignore
```

---

## Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/)
- [Node.js 18+](https://nodejs.org/)
- [Java 17+](https://adoptium.net/)
- [Maven 3.8+](https://maven.apache.org/)

---

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/Fouad-devv/GMPP-Maintenance-Preventive.git
cd GMPP-Maintenance-Preventive
```

### 2. Start Postgres + Keycloak

```bash
docker-compose up -d
```

- PostgreSQL will be available at `localhost:5432`
- Keycloak will be available at `http://localhost:8081`

Wait ~30 seconds for Keycloak to fully start.

### 3. Configure Keycloak

1. Open `http://localhost:8081`
2. Login with `admin` / `admin`
3. Create a realm named `JL_Project`
4. Create a client for the frontend (e.g. `gmpp-client`)
5. Create roles: `admin`, `technicien`, `responsable`
6. Create a test user and assign a role

### 4. Configure the Backend

```bash
cd GL_Back/GL/src/main/resources
cp application.properties.example application.properties
```

Edit `application.properties` and fill in your values:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=GLProject
spring.datasource.password=GLProject

keycloak.server-url=http://localhost:8081
keycloak.realm=JL_Project
keycloak.admin-username=YOUR_KEYCLOAK_ADMIN
keycloak.admin-password=YOUR_KEYCLOAK_PASSWORD
```

### 5. Run the Backend

```bash
cd GL_Back/GL
./mvnw spring-boot:run
```

Backend runs on `http://localhost:5000/api`

### 6. Configure the Frontend

```bash
cd GL_Front
cp .env.example .env
```

Edit `.env` and set your Keycloak client info:

```env
VITE_KEYCLOAK_URL=http://localhost:8081
VITE_KEYCLOAK_REALM=JL_Project
VITE_KEYCLOAK_CLIENT_ID=gmpp-client
VITE_API_URL=http://localhost:5000
```

### 7. Run the Frontend

```bash
cd GL_Front
npm install
npm run dev
```

Frontend runs on `http://localhost:5173`

---

## Features

- **Dashboard** — KPIs: machine availability, intervention rate, monthly costs, average duration
- **Machines** — Add, edit, delete machines with status tracking
- **Maintenance** — Manage maintenance points and schedules
- **Interventions** — Plan and track interventions with cost and duration
- **Planning** — Calendar view of scheduled interventions
- **Reports** — Generate PDF reports for machines and interventions
- **Users** — Admin panel to create and manage users with roles

---

## Roles

| Role | Access |
|------|--------|
| `admin` | Full access to all features including user management |
| `responsable` | Access to dashboard, machines, interventions, reports |
| `technicien` | View and update assigned interventions only |

---

## API Base URL

```
http://localhost:5000/api
```

Main endpoints:
- `GET /api/dashboard/kpis`
- `GET/POST /api/machines`
- `GET/POST /api/interventions`
- `GET/POST /api/maintenance-points`
- `GET/POST /api/planning`
- `GET /api/reports`
- `GET/POST /api/users`

---

Author: **Fouad BANAN** — [Portfolio](https://fouad-banan.vercel.app) · [GitHub](https://github.com/Fouad-devv)
