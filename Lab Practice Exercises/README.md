<div align="center">

# 🎓 CAMPUSFLOW

### Academic Management & Full-Stack Engineering

**Wipro TalentNext | Individual Practical Portfolio**

![Status](https://img.shields.io/badge/CORE_STACK-VERIFIED-0F766E?style=for-the-badge)
![Labs](https://img.shields.io/badge/LAB_GUIDES-39-2563EB?style=for-the-badge)
![Architecture](https://img.shields.io/badge/ARCHITECTURE-MICROSERVICES-7C3AED?style=for-the-badge)
![Developer](https://img.shields.io/badge/DEVELOPER-CHETAN_KALAGARLA-10203A?style=for-the-badge)

<br>

**A unified academic workspace built using modern full-stack technologies,
distributed microservices, secure authentication and event-driven architecture.**

<br>

[Explore Exercises](Labs/README.md) ·
[Architecture](Documentation/ARCHITECTURE.md) ·
[Getting Started](START_HERE.md) ·
[Capstone Guide](Documentation/CAPSTONE_RUNBOOK.md)

</div>

---

## 🌐 Project Overview

**CampusFlow** is an academic management system developed as part of the
Wipro TalentNext individual full-stack practical assignment.

The project brings together backend engineering, frontend development,
database management, distributed systems, authentication and API testing
within a single structured learning workspace.

It demonstrates the evolution of a traditional monolithic application
into an independent microservices-based architecture.

---

## ✨ Project Highlights

<table>
<tr>
<td width="50%">

### 🎓 Academic Management

- Student registration and management
- Course management
- Academic marks management
- Department filtering
- Search, sorting and pagination
- Academic performance dashboard

</td>
<td width="50%">

### ⚡ Distributed Architecture

- Independent Spring Boot services
- Eureka service discovery
- API Gateway
- OpenFeign communication
- Resilience4J circuit breaker
- Apache Kafka notifications

</td>
</tr>

<tr>
<td width="50%">

### 🔐 Security

- JWT authentication
- Role-based authorization
- Protected API endpoints
- Request validation
- Global exception handling

</td>
<td width="50%">

### 🎨 Frontend Engineering

- Responsive React dashboard
- Angular Material workspace
- Interactive data visualization
- Reactive and template-driven forms
- Component-based architecture

</td>
</tr>
</table>

---

## 🛠️ Technology Stack

<div align="center">

### Backend

![Java](https://img.shields.io/badge/Java_21-E76F00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-0F766E?style=for-the-badge&logo=spring&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

### Frontend

![React](https://img.shields.io/badge/React-10203A?style=for-the-badge&logo=react&logoColor=61DAFB)
![Angular](https://img.shields.io/badge/Angular-DD0031?style=for-the-badge&logo=angular&logoColor=white)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=for-the-badge&logo=typescript&logoColor=white)
![Node.js](https://img.shields.io/badge/Node.js-339933?style=for-the-badge&logo=nodedotjs&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=for-the-badge&logo=vite&logoColor=white)

### Database & Infrastructure

![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Kafka](https://img.shields.io/badge/Apache_Kafka-231F20?style=for-the-badge&logo=apachekafka&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![JWT](https://img.shields.io/badge/JWT_Authentication-7C3AED?style=for-the-badge&logo=jsonwebtokens&logoColor=white)

### Testing & Development

![JUnit](https://img.shields.io/badge/JUnit-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)
![Postman](https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)

</div>

---

## 🏗️ System Architecture

<div align="center">

<img src="Documentation/Architecture.png" alt="CampusFlow System Architecture" width="950">

</div>

The application uses independently running backend services connected
through an API Gateway and Eureka service registry.

Student registration events are published through Apache Kafka,
while Resilience4J provides graceful fallback when a dependent
service is unavailable.

---

## 📚 Practical Exercise Portfolio

| Module | Exercise Guides | Topics Covered |
|:---|:---:|---|
| Spring Boot & Backend | 13 | REST, JPA, validation, testing, Swagger, microservices |
| React Development | 9 | Components, hooks, forms, routing, Context API |
| TypeScript & Angular | 10 | TypeScript, binding, directives, services, Material |
| Capstone Project | 7 | Architecture, security, Kafka, resilience, integration |
| **Total** | **39** | **Full-stack engineering** |

> Day 23 is intentionally omitted because it was not specified
> in the supplied exercise schedule.

### 📂 Explore Day-Wise Exercises

- [Backend Exercises — Days 01–13](Labs/Day-01-Spring-REST)
- [React Exercises — Days 14–22](Labs/Day-14-React-Setup)
- [TypeScript Exercise — Day 24](Labs/Day-24-TypeScript)
- [Angular Exercises — Days 25–33](Labs/Day-25-Angular-CLI)
- [Capstone Project](Labs/Capstone)

[**View the complete exercise index →**](Labs/README.md)

Each exercise directory includes its objective, implementation
references, execution steps and screenshot placeholders for
practical evidence.

---

## 📡 Microservices Architecture

| Service | Port | Responsibility |
|---|:---:|---|
| API Gateway | `8080` | API routing and authentication |
| Student Service | `8081` | Student records and registration |
| Course Service | `8082` | Course information |
| Marks Service | `8083` | Academic scores and notifications |
| Eureka Server | `8761` | Service discovery |
| Apache Kafka | `9092` | Event-driven communication |

---

## 🔄 Event-Driven Workflow

```mermaid
flowchart LR
    A[Student Registration] --> B[API Gateway]
    B --> C[Student Service]
    C --> D[(MySQL)]
    C --> E[Apache Kafka]
    E --> F[Marks Service]
    F --> G[Registration Notification]

    style A fill:#10203a,stroke:#5eead4,color:#ffffff
    style B fill:#0f766e,stroke:#5eead4,color:#ffffff
    style C fill:#2563eb,stroke:#93c5fd,color:#ffffff
    style D fill:#10203a,stroke:#5eead4,color:#ffffff
    style E fill:#7c3aed,stroke:#c4b5fd,color:#ffffff
    style F fill:#2563eb,stroke:#93c5fd,color:#ffffff
    style G fill:#0f766e,stroke:#5eead4,color:#ffffff
```

---

## 🛡️ Fault Tolerance

CampusFlow implements the circuit breaker pattern using Resilience4J.

```mermaid
stateDiagram-v2
    [*] --> CLOSED
    CLOSED --> OPEN: Failure threshold reached
    OPEN --> HALF_OPEN: Wait duration elapsed
    HALF_OPEN --> CLOSED: Successful recovery
    HALF_OPEN --> OPEN: Service still unavailable
```

### Actual Recovery Verification

| Test | Observed Result |
|---|---|
| Normal service communication | Available: True |
| Course Service stopped | Fallback response received |
| Circuit breaker failure state | OPEN |
| Course Service restarted | Communication restored |
| Final circuit breaker state | CLOSED |
| Final recorded failure rate | 0.0% |

---

## 🔑 Role-Based Authentication

| Role | Students | Courses | Marks |
|---|---|---|---|
| Admin | Read & Write | Read & Write | Read & Write |
| Faculty | Read | Read & Write | Read & Write |
| Student | Read | Read | Read |

Authentication and authorization are enforced by backend services
when the secure profile is enabled.

The local training implementation includes demonstration accounts.
It is not intended for handling real confidential student records.

---

## 📁 Repository Structure

```text
CampusFlow-TalentNext-FullStack-Labs/
│
├── Backend/
│   ├── rest-basics/
│   ├── monolith/
│   ├── student-service/
│   ├── course-service/
│   ├── marks-service/
│   ├── eureka-server/
│   ├── api-gateway/
│   └── pom.xml
│
├── Frontend/
│   ├── react-app/
│   ├── angular-app/
│   ├── typescript-lab/
│   └── node-lab/
│
├── Database/
│   ├── init.sql
│   └── verification.sql
│
├── Labs/
│   ├── Day-01-Spring-REST/
│   ├── Day-02-Spring-Data-JPA/
│   ├── ...
│   ├── Day-33-Angular-Material/
│   └── Capstone/
│
├── Documentation/
│   ├── Architecture.png
│   ├── ARCHITECTURE.md
│   ├── CAPSTONE_RUNBOOK.md
│   ├── CampusFlow.postman_collection.json
│   └── VALIDATION.md
│
├── scripts/
├── compose.yaml
├── START_HERE.md
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

- Java JDK 21
- Apache Maven 3.9+
- Node.js and npm
- Docker Desktop
- Git
- Postman (for API exercises)

### 1. Clone the Repository

```bash
git clone https://github.com/ChetanKalagarla/CampusFlow-TalentNext-FullStack-Labs.git

cd CampusFlow-TalentNext-FullStack-Labs
```

### 2. Start MySQL and Kafka

```powershell
docker compose up -d mysql kafka

docker compose ps
```

### 3. Start the Secure Microservices

```powershell
$env:MYSQL_PORT = "13306"

powershell -ExecutionPolicy Bypass -File scripts/Start-Microservices.ps1 -MySQL -Secure -Kafka
```

All secure services must use the same JWT signing key. The
launcher generates a shared local key if none is supplied.
Do not commit JWT signing keys to GitHub.

### 4. Start the React Frontend

Open another terminal at the repository root.

```powershell
cd Frontend/react-app

npm.cmd install

$env:VITE_BACKEND_MODE = "gateway"

$env:VITE_AUTH_REQUIRED = "true"

npm.cmd run dev -- --port 5174 --strictPort
```

Open:

**http://localhost:5174**

### 5. Angular Practice Application

Angular uses a separate training monolith.

After building the backend, run the monolith from the
repository root on port 8085:

```powershell
$env:MYSQL_PORT = "13306"

java -jar Backend/monolith/target/monolith-1.0.0.jar --spring.profiles.active=mysql --server.port=8085 --server.address=127.0.0.1
```

In another terminal at the repository root:

```powershell
cd Frontend/angular-app

npm.cmd install

npm.cmd exec -- ng serve --host 127.0.0.1 --proxy-config proxy.monolith.json
```

Open:

**http://localhost:4200**

---

## 🔗 Local Application Endpoints

| Application | URL |
|---|---|
| React Dashboard | http://localhost:5174 |
| Angular Workspace | http://localhost:4200 |
| Eureka Dashboard | http://localhost:8761 |
| API Gateway | http://localhost:8080 |
| REST Basics | http://localhost:8070 |
| Angular Practice Backend | http://localhost:8085 |
| Swagger API Documentation | http://localhost:8085/swagger-ui.html |
| Node.js Exercise | http://localhost:3001/students |

These are local development URLs, not publicly hosted demo links.

---

## 🧪 Testing & Validation

Backend automated tests:

```powershell
cd Backend

mvn test
```

### Verified Execution Results

| Component | Status |
|---|:---:|
| Maven Backend Test Run | ✅ BUILD SUCCESS |
| React Dashboard | ✅ Running |
| Angular Dashboard | ✅ Running |
| MySQL Connectivity | ✅ Verified |
| Microservice Health Checks | ✅ UP |
| Eureka Discovery | ✅ Verified |
| JWT Authentication | ✅ Verified |
| Role-Based Authorization | ✅ HTTP 403 Verified |
| Kafka Notifications | ✅ Verified |
| Circuit Breaker Recovery | ✅ Verified |
| Spring Data JPA Pagination | ✅ Verified |
| Swagger API Documentation | ✅ Running |
| TypeScript Compilation | ✅ Successful |
| Node.js Server | ✅ Started |

> The core application components have been demonstrated
> locally. Individual lab evidence, remaining exercise checks
> and documentation are being updated progressively.

---

## 📂 Practical Submission & Demonstration

| Deliverable | Link |
|---|---|
| 📄 Hands-on Lab Execution Evidence (49 Pages) | [View PDF](./CampusFlow_Lab_Execution_Evidence_Chetan_Kalagarla.pdf) |
| 🎬 Capstone Project Demonstration | [Watch / Download Video](./CampusFlow_Demonstration_Chetan_Kalagarla.mp4) |


## 📖 Project Documentation

| Document | Description |
|---|---|
| [Getting Started](START_HERE.md) | Installation and startup instructions |
| [Lab Index](Labs/README.md) | Complete exercise navigation |
| [Architecture](Documentation/ARCHITECTURE.md) | System design and components |
| [Capstone Runbook](Documentation/CAPSTONE_RUNBOOK.md) | Secure microservices workflow |
| [Postman Collection](Documentation/CampusFlow.postman_collection.json) | API testing collection |
| [Validation Report](Documentation/VALIDATION.md) | Initial source validation |
| [SQL Verification](Database/verification.sql) | Database queries |
| [Demonstration Guide](Documentation/DEMO_CHECKLIST.md) | Final presentation checklist |

---

## 💡 Learning Outcomes

Through this individual project, the practical experience includes:

- Designing RESTful APIs using Spring Boot
- Connecting applications to relational databases using JPA
- Developing React and Angular frontend applications
- Implementing secure role-based authentication
- Understanding distributed service communication
- Handling failures through circuit breakers
- Implementing event-driven workflows with Kafka
- Performing API validation and automated testing
- Managing project source code using Git and GitHub

GenAI assistance has been used for development guidance,
troubleshooting and documentation, with actual execution
and verification performed in the local development environment.

---

## ⚠️ Project Scope

CampusFlow is an educational full-stack project prepared for
Wipro TalentNext practical learning. It is not a production-hardened
student information system.

Use synthetic data and local demonstration credentials only.

---

<div align="center">

## 👨‍💻 Developer

### Chetan Kalagarla

**B.Tech — Computer Science and Engineering**

**Wipro TalentNext | Individual Assignment**

[![GitHub](https://img.shields.io/badge/GitHub-ChetanKalagarla-10203A?style=for-the-badge&logo=github&logoColor=white)](https://github.com/ChetanKalagarla)

<br>

![Footer](https://img.shields.io/badge/CAMPUSFLOW-LEARN_%E2%80%A2_BUILD_%E2%80%A2_INNOVATE-0F766E?style=for-the-badge)

**Built for learning. Designed for clarity. Engineered for scalability.**

</div>
