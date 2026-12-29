# CampusFlow architecture

## Monolith

```mermaid
flowchart LR
 A[React or Angular] --> B[Spring Boot monolith :8080]
 B --> S[Student module]
 B --> C[Course module]
 B --> M[Marks module]
 B --> D[Department module]
 S --> R[(MySQL studentdb)]
 C --> R
 M --> R
 D --> R
```

The monolith shares a JVM, data source and deployment. Student has one Address, many Courses and one academic Department; Department has many Students. Modules access repositories in the same service. Marks records identify student and course. In microservices, services own databases and communicate over HTTP or Kafka, rather than via cross-database relationships.

## Capstone

[View the PNG architecture diagram](Architecture.png). The Graphviz source is architecture.dot.

```mermaid
flowchart LR
 R[React :5173] -->|JWT REST| G[API Gateway :8080]
 G -->|lb student-service| S[Student :8081]
 G -->|lb course-service| C[Course :8082]
 G -->|lb marks-service| M[Marks :8083]
 S --> SD[(student_service)]
 C --> CD[(course_service)]
 M --> MD[(marks_service)]
 S -->|OpenFeign + Circuit breaker| C
 S -->|Student registered| K[Kafka student-events]
 K -->|Consumer| M
 E[Eureka :8761] -. discovery .-> G
 E -. discovery .-> S
 E -. discovery .-> C
 E -. discovery .-> M
```

## Data model

| Table | Key and relevant fields |
| --- | --- |
| students | student_id, student_name, department, email (unique), marks, roll_number, gender |
| address | id, street, city, postal_code |
| departments | id, department_name |
| courses | id, course_code, course_name, credits |
| student_courses | student_id, course_id (monolith only) |
| marks | id, student_id, course_id, score |
| notification | event_id (primary key), student_id, message, received_at (Marks Service only) |

Monolith relationships: Student ↔ Address one-to-one; Department ↔ Students one-to-many; Student ↔ Course many-to-many via join table. Independent services keep IDs instead of shared JPA relationships. The capstone uses synthetic example records and does not validate cross-service referential integrity for marks.

## API contract

| Method | Direct path | Gateway path |
| --- | --- | --- |
| GET, POST | /students | /api/students |
| GET, PUT, DELETE | /students/{id} | /api/students/{id} |
| GET | /students/page | /api/students/page |
| GET | /students/search | /api/students/search |
| GET | /students/exact-name | /api/students/exact-name |
| GET | /students/average | /api/students/average |
| GET | /students/course-catalog | /api/students/course-catalog |
| GET, POST | /courses | /api/courses |
| GET, PUT, DELETE | /courses/{id} | /api/courses/{id} |
| GET, POST | /marks | /api/marks |
| GET, PUT, DELETE | /marks/{id} | /api/marks/{id} |
| GET | /marks/notifications | /api/marks/notifications |
| POST | — | /api/auth/login |

The monolith adds /departments and student relationship endpoints; it does not have service discovery, notification or authentication endpoints. All source paths are consolidated so labs build on the same domain.
