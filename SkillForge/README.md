# SkillForge - Employee Skill & Resource Management Portal

A full-stack web application for managing employee skills, certifications, project allocations, and AI-powered recommendations.

## Tech Stack

| Layer | Technology |
|---|---|
| **Backend** | Spring Boot 3.2, Java 17 |
| **Database** | H2 (In-Memory) with JPA/Hibernate |
| **Frontend** | React 18, Tailwind CSS, Babel |
| **Build** | Maven |

## Features

1. **Manager Dashboard** - Real-time stats, skill charts, department distribution, cert alerts
2. **Employee Profiles** - CRUD operations, grid/list views, search & filter, detailed profiles
3. **Skill Tracking** - Skill inventory by category, proficiency tracking, employee breakdown
4. **Certification Management** - Status tracking (active/expiring/expired), add new certs
5. **Project Allocation** - Assign/remove team members, required skills, budget tracking
6. **Skill Gap Analysis** - Per-project gap visualization, required vs actual proficiency
7. **AI Recommendations** - Weighted scoring engine to match employees to projects

## Project Structure

```
SkillForge/
|-- pom.xml
|-- README.md
|-- src/main/java/com/skillforge/
|   |-- SkillForgeApplication.java
|   |-- model/
|   |   |-- Employee.java
|   |   |-- Skill.java
|   |   |-- Certification.java
|   |   |-- Project.java
|   |   |-- RequiredSkill.java
|   |-- dto/
|   |   |-- EmployeeDTO.java
|   |   |-- ProjectDTO.java
|   |   |-- DashboardDTO.java
|   |   |-- RecommendationDTO.java
|   |   |-- SkillGapDTO.java
|   |   |-- (+ SkillDTO, CertDTO, RequiredSkillDTO)
|   |-- repository/
|   |   |-- EmployeeRepository.java
|   |   |-- ProjectRepository.java
|   |   |-- SkillRepository.java
|   |   |-- CertificationRepository.java
|   |-- service/
|   |   |-- EmployeeService.java
|   |   |-- ProjectService.java
|   |   |-- DashboardService.java
|   |   |-- AIRecommendationService.java
|   |   |-- SkillGapService.java
|   |-- controller/
|   |   |-- EmployeeController.java
|   |   |-- ProjectController.java
|   |   |-- DashboardController.java
|   |   |-- AIController.java
|   |   |-- SkillGapController.java
|   |-- config/
|   |   |-- CorsConfig.java
|   |   |-- DataInitializer.java
|-- src/main/resources/
|   |-- application.properties
|   |-- static/
|       |-- index.html  (React Frontend)
```

## How to Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Steps
```bash
# 1. Navigate to project directory
cd SkillForge

# 2. Build and run
mvn spring-boot:run

# 3. Open in browser
http://localhost:8080

# 4. H2 Console (optional)
http://localhost:8080/h2-console
# JDBC URL: jdbc:h2:mem:skillforgedb
# Username: sa / Password: (empty)
```

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/employees` | Get all employees with skills & certs |
| GET | `/api/employees/{id}` | Get employee by ID |
| POST | `/api/employees` | Create new employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| POST | `/api/employees/{id}/certifications` | Add certification |
| GET | `/api/projects` | Get all projects |
| GET | `/api/projects/{id}` | Get project by ID |
| POST | `/api/projects` | Create new project |
| POST | `/api/projects/{pid}/assign/{eid}` | Assign employee to project |
| DELETE | `/api/projects/{pid}/remove/{eid}` | Remove employee from project |
| GET | `/api/dashboard` | Get dashboard statistics |
| GET | `/api/ai/recommend/{projectId}` | Get AI recommendations |
| GET | `/api/skillgap/{projectId}` | Get skill gap analysis |

## AI Scoring Algorithm

```
finalScore = (skillCoverage x 0.40) + (avgProficiency x 0.35) + (availability x 0.25)
```

- **Skill Coverage (40%)**: Percentage of required skills the employee possesses
- **Avg Proficiency (35%)**: Average proficiency score across matched skills (capped at 120%)
- **Availability (25%)**: Employee current availability percentage

## Architecture

```
Browser (React 18 + Tailwind CSS)
       |
       v
REST API (Spring Boot Controllers)
       |
       v
Service Layer (Business Logic + AI Engine)
       |
       v
Repository Layer (Spring Data JPA)
       |
       v
H2 In-Memory Database
```

## Seed Data

The application auto-seeds the database with:
- **10 Employees** across 6 departments
- **50+ Skills** in 11 categories
- **17 Certifications** with varying statuses
- **6 Projects** with required skills and team assignments

## License
MIT License
