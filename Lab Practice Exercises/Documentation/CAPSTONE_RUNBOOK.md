# Secure microservice capstone runbook

Stop the monolith and any older services first. Ports: Eureka 8761, Student 8081, Course 8082, Marks 8083, Gateway 8080, MySQL 3306, Kafka 9092, React 5173.

## 1. Infrastructure

From the project root:

```powershell
docker compose up -d mysql kafka
docker compose ps
docker compose exec kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --if-not-exists --topic student-events --partitions 1 --replication-factor 1
```

If Docker is unavailable, install MySQL and Kafka locally, run the SQL init script, and create the topic using your Kafka distribution. For a first smoke test omit -MySQL and -Kafka (H2 data is temporary and events are disabled).

## 2. Compile and launch

Run this from the CampusFlow folder. It starts a new PowerShell window per Java application and creates a shared random local JWT secret for the processes if one is not supplied.

```powershell
powershell -ExecutionPolicy Bypass -File scripts/Start-Microservices.ps1 -MySQL -Secure -Kafka
```

Check http://localhost:8761/ for STUDENT-SERVICE, COURSE-SERVICE, MARKS-SERVICE and API-GATEWAY. Registration/discovery can take a short time. Check each console for errors before continuing.

Alternatively run separate Maven commands from Backend. Use the **same** CAMPUS_JWT_SECRET environment variable in each terminal (minimum 32 bytes, don't commit):

```powershell
mvn -pl eureka-server spring-boot:run
mvn -pl student-service spring-boot:run "-Dspring-boot.run.profiles=mysql,secure" "-Dspring-boot.run.arguments=--campus.kafka.enabled=true"
mvn -pl course-service spring-boot:run "-Dspring-boot.run.profiles=mysql,secure"
mvn -pl marks-service spring-boot:run "-Dspring-boot.run.profiles=mysql,secure" "-Dspring-boot.run.arguments=--campus.kafka.enabled=true"
mvn -pl api-gateway spring-boot:run "-Dspring-boot.run.profiles=secure"
```

## 3. React

```powershell
powershell -ExecutionPolicy Bypass -File scripts/Start-React.ps1 -Secure
```

Open http://localhost:5173 and sign in. Local-only demo credentials (override with environment variables CAMPUS_ADMIN_PASSWORD, CAMPUS_FACULTY_PASSWORD, CAMPUS_STUDENT_PASSWORD before launching gateway).

| Username | Password | Role |
| --- | --- | --- |
| admin | CampusAdmin1! | ADMIN |
| faculty | CampusFaculty1! | FACULTY |
| student | CampusStudent1! | STUDENT |

The JWT expires in one hour and stays in React memory; refresh/sign-out clears it. Admin writes students, course and marks. Faculty writes course and marks. Student can read the synthetic demo records. All protected routes are enforced server-side when secure profile is active. This is a classroom role-based illustration, not student-record privacy/account ownership enforcement.

## 4. Postman and Swagger

Import `CampusFlow.postman_collection.json`. Login first; the collection captures the token in a collection variable. Send the gateway requests. Use direct student, course and marks Swagger at 8081–8083 /swagger-ui.html. In secure mode, protected requests need an Authorization: Bearer header. The collection includes local mode requests separately. In early microservice lab mode, launch without -Secure and direct APIs can be tested unauthenticated.

## 5. Kafka proof

Register a unique-email student via the gateway. Check Student Service logs for published event, Marks Service logs for received event, and GET /api/marks/notifications using a JWT. Refresh the Marks page. Each event ID is the consumer's record key; repeated delivery is ignored if it already exists. The learning producer is asynchronous, not a transactional outbox: a broker/send failure may lose the event, so don't claim delivery guarantees or production readiness.

## 6. Circuit breaker proof

Use GET /api/students/course-catalog (authenticated as required). Stop Course Service; wait for Eureka refresh, then repeat several times. Expect an HTTP 200 fallback body with available=false. Review student service logs and /actuator/circuitbreakers or /actuator/circuitbreakerevents (use bearer token with the secure student service). Three failed calls in the five-call sliding window must satisfy a 50% failure threshold. Wait 10 seconds, restart Course Service, wait for discovery and call repeatedly to observe HALF_OPEN then CLOSED. Do not assert exact timing: discovery, retries and health checks affect when failures become visible.

## 7. Shutdown

Close Java and frontend terminal processes (Ctrl+C). `docker compose stop` retains data. `docker compose down` removes containers while retaining named volumes. Do not use down -v unless you intend to delete MySQL data.
