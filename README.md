<div align="center">

# 📝 ExamFlow

### Online Examination and Assessment System

*One place to schedule exams, submit answers and review results.*

![Wipro TalentNext](https://img.shields.io/badge/Wipro-TalentNext-172D50?style=for-the-badge)
![Full Stack](https://img.shields.io/badge/Full_Stack-Development-2457C5?style=for-the-badge)
![Exam modules](https://img.shields.io/badge/Exam_Modules-6-087F72?style=for-the-badge)
![Lab guides](https://img.shields.io/badge/Lab_Guides-40-172D50?style=for-the-badge)

**Capstone Project & Hands-on Lab Practice Exercises**

**Praveen Kumar Reddy Papasani · 2300031429**

[Capstone](./Capstone_Project/) · [Lab exercises](./Lab_Practice_Exercises/) · [Quick start](#quick-start) · [Testing](#testing)

</div>

---

## 📖 About this repository

This repository brings together two projects from my Wipro TalentNext Full Stack Development coursework at KL University.

| Project | What you can explore |
|---|---|
| [ExamFlow](./Capstone_Project/) | Schedule a timed exam, answer questions as a student and review scores as faculty. |
| [Student Management System](./Lab_Practice_Exercises/StudentSystem/) | Follow a student record from a Spring REST endpoint through MySQL, then explore service discovery, routing, messaging and frontend development. |

## 📂 Repository structure

```text
WTN_Phase2_2300031429/
├── Capstone_Project/
│   ├── Backend/              Spring Boot application
│   ├── Frontend/             React components and Vite build
│   ├── START_WINDOWS.bat     Windows launcher
│   └── README.md             Edition-specific instructions
├── Lab_Practice_Exercises/
│   ├── Day-01-Spring-REST/   First practical
│   ├── …                     Day-wise guides and screenshot folders
│   ├── Day-40-Final-Demo/    Evaluation checklist
│   ├── StudentSystem/        Shared lab source, SQL and Postman requests
│   └── README.md             Lab setup and architecture
├── .gitignore
└── README.md
```

---

## 🎯 Capstone project · ExamFlow

The case study asks faculty to set a **60-question exam lasting 60 minutes**. ExamFlow stores a copy of the selected questions when the exam is published. A later change to the question bank therefore leaves the scheduled exam and its answer key unchanged.

### What each user can do

| Role | Actions |
|---|---|
| Administrator | Create accounts, manage the question bank, schedule exams and inspect results across faculty. |
| Faculty | Write MCQs and programming questions, assign marks, publish exams, review code and compare class performance. |
| Student | Register, start or resume a timed attempt, submit answers and view results and notifications. |

### How an attempt is evaluated

- **Timer** — The server uses the earlier of the student's time limit and the scheduled closing time. Leaving the exam does not pause the clock.
- **Objective answers** — The server compares each answer with the stored key. Incorrect and unanswered MCQs earn zero marks.
- **Programming answers** — Faculty read submitted code and assign marks using a rubric. The application stores code as text and does not execute it.
- **Analytics** — Finalized results contribute to the class average, highest score and pass rate. The demo uses a 40% pass threshold.

For example, on a paper with 60 one-mark MCQs, 40 correct answers, 5 incorrect answers and 15 blanks give **40/60 = 66.7%**.

### 🏗️ Architecture

The single-port edition runs six modules in one Spring Boot process. React and the REST APIs share **http://localhost:8080**. MySQL runs separately on its database port.

```mermaid
flowchart TD
    UI["React · Student, faculty and admin views"] --> Web["Spring Boot · 8080"]
    Web --> Auth["Authentication"]
    Web --> Bank["Question bank"]
    Web --> Exams["Exam scheduling"]
    Web --> Attempts["Timed assessment"]
    Web --> Results["Results and analytics"]
    Web --> Alerts["Notifications"]
    Bank -->|Question snapshot| Exams
    Exams -->|Scheduled paper| Attempts
    Attempts -->|MCQ score and code submissions| Results
    Exams --> Alerts
    Results --> Alerts
    Auth & Bank & Exams & Attempts & Results & Alerts --> DB[("MySQL · examflow")]
```

| Module | Main endpoint | MySQL table |
|---|---|---|
| AuthService | `POST /api/auth/login` | `exam_users` |
| QuestionService | `GET /api/questions` | `exam_questions` |
| ExamService | `POST /api/exams` | `exam_exams` |
| AssessmentService | `POST /api/attempts/start` | `exam_attempts` |
| ResultService | `GET /api/analytics` | `exam_results` |
| NotificationService | `GET /api/notifications` | `exam_notifications` |

Each table stores a record ID, a JSON payload and a sequence number. ExamFlow uses Spring JDBC and bearer sessions. The separate Student Management labs demonstrate Spring Data JPA and JWT.

### ⚙️ Technology stack

<div align="center">

![Java](https://img.shields.io/badge/Java-17%2B-172D50?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.5-087F72?style=for-the-badge&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-18-2457C5?style=for-the-badge&logo=react&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-172D50?style=for-the-badge&logo=mysql&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-6-2457C5?style=for-the-badge&logo=vite&logoColor=white)

</div>

## Quick start

Use a JDK 17 or 21, Maven 3.9+, Node.js 22 with npm, and MySQL 8. Open the repository root in a terminal.

1. Start MySQL. On a fresh installation, open `Capstone_Project/database/setup.sql` in MySQL Workbench and run it. Existing users can reuse the `examflow` database.
2. Set `DB_USER` and `DB_PASSWORD` locally. The default username is `root`. Keep credentials out of source control.
3. On Windows, run the following from PowerShell. The launcher builds the React bundle, packages Spring Boot and prompts for a password if necessary.

```powershell
cd Capstone_Project
.\START_WINDOWS.bat
```

4. Wait for `Started Boot`. Check [application health](http://localhost:8080/health), then open [ExamFlow](http://localhost:8080).

<details>
<summary>Manual build with VS Code and Eclipse</summary>

From the repository root, build React in the VS Code terminal.

```bash
cd Capstone_Project/Frontend
npm install
npm run build
```

Import `Capstone_Project/Backend` as an existing Maven project in Eclipse. Refresh the project so the generated static files are included. Create a Java Application configuration for `exam.Boot`, leave program arguments empty and add `DB_PASSWORD` under **Environment**. Run once. Rebuild React and refresh Eclipse after frontend edits.

</details>

<details>
<summary>Using the earlier six-process ExamFlow edition?</summary>

If your setup script is under `Backend/database/` and your React build uses a separate Vite server, follow the [original capstone instructions](./Capstone_Project/README.md). That edition runs AuthService, QuestionService, ExamService, AssessmentService, ResultService and NotificationService on ports 8081–8086 respectively, with React on 5173. Run only one edition against the database at a time.

</details>

### 🎬 Five-minute demonstration

1. Select **Faculty demo**, sign in and open **Question bank**.
2. Choose **Exams → Create demo exam**. Check the question count, duration and total marks.
3. Open a private browser window and choose **Student demo**. Answer several questions, wait for **Saved**, then exit and resume.
4. Submit early and inspect the score. Return to the faculty window and refresh **Results** and **Analytics**.
5. For a manual review example, publish a custom exam with a programming question. Submit code as a student, then grade it as faculty.

> Use sample data only. The included accounts are intended for local demonstrations.

## Testing

The single-port edition includes an optional Python 3 integration script. Run it from the repository root against a fresh test database while the application is running. It creates users, exams and submissions.

```bash
python Capstone_Project/scripts/smoke_test.py
```

| Check | Expected behavior |
|---|---|
| Student requests the faculty question bank | Access denied |
| Student resumes an active exam | Same attempt and deadline |
| Student submits twice | One result |
| Time expires | Saved answers are evaluated and late changes are rejected |
| Faculty grades a programming answer | The score and review status update |

These are expected outcomes. The module logic was exercised with temporary in-memory storage. Full Spring Boot, MySQL and browser verification remains open.

---

## 🎓 Lab practice exercises · Student Management

The [40 day-wise guides](./Lab_Practice_Exercises/) share source projects so each exercise builds on the previous one.

| Days | Topics | Source |
|---|---|---|
| 01–07 | REST CRUD, JPA relationships, validation, Mockito, MockMvc and OpenAPI | [Spring Boot monolith](./Lab_Practice_Exercises/StudentSystem/monolith/) |
| 08–13 | Independent services, Eureka, OpenFeign, Gateway, Resilience4J and Kafka | [Registry](./Lab_Practice_Exercises/StudentSystem/registry/) · [Gateway](./Lab_Practice_Exercises/StudentSystem/gateway/) · [Students](./Lab_Practice_Exercises/StudentSystem/students/) |
| 14–23 | JSX, hooks, forms, routing, context and API integration | [React and Node.js](./Lab_Practice_Exercises/StudentSystem/react/) |
| 24–33 | TypeScript, Angular components, dependency injection, forms and Material | [Angular](./Lab_Practice_Exercises/StudentSystem/angular/) |
| 34–40 | Architecture, authentication, event handling, testing and demonstration | [Final demo checklist](./Lab_Practice_Exercises/Day-40-Final-Demo/) |

### Lab resources

| Resource | Open |
|---|---|
| Setup, service dependencies and architecture | [Lab guide](./Lab_Practice_Exercises/README.md) |
| MySQL schemas and record checks | [Setup SQL](./Lab_Practice_Exercises/StudentSystem/setup.sql) · [Verification SQL](./Lab_Practice_Exercises/StudentSystem/verify.sql) |
| API examples | [Postman collection](./Lab_Practice_Exercises/StudentSystem/Student.postman_collection.json) |
| Distributed services | [Courses](./Lab_Practice_Exercises/StudentSystem/courses/) · [Marks](./Lab_Practice_Exercises/StudentSystem/marks/) |
| Event broker | [Kafka Compose file](./Lab_Practice_Exercises/StudentSystem/compose.yaml) |
| Days 9–11 illustrated walkthrough | [Watch the sample video](./Lab_Practice_Exercises/Student-Management-Demo.mp4) · Sample outputs with on-screen explanations |
| Practical guides | [Eureka](./Lab_Practice_Exercises/Day-09-Eureka/) · [Gateway](./Lab_Practice_Exercises/Day-10-Gateway/) · [Circuit breaker](./Lab_Practice_Exercises/Day-11-Circuit-Breaker/) |

> **Port conflict:** The Student Management gateway also uses port 8080. Stop ExamFlow before starting the gateway. The standalone student monolith uses port 8090.

---

<div align="center">

### Praveen Kumar Reddy Papasani

**2300031429 · B.Tech Computer Science and Engineering · KL University**

Wipro TalentNext · Full Stack Development

</div>
