# Final demonstration and submission

## Recommended 5-minute order

1. Introduce CampusFlow: student records are often scattered, so this gives an organized registration, course and marks workspace.
2. Show architecture and independent MySQL schemas; explain monolith vs distributed services.
3. Open Eureka and show registered services; compare direct service URL with gateway URL.
4. Sign in as admin with JWT and register a student; show CRUD, validation, search, sorting and pagination.
5. Open Swagger, Postman and MySQL records. Show a 401 without JWT and 403 for an unauthorized student-role write.
6. Show Kafka registration producer, consumer and Marks notification; explain event ID and local limitations.
7. Stop Course Service, invoke catalog to trigger circuit-breaker fallback, then recover.
8. Show test results, GitHub files, and actual screenshots.

## Deliverables
- [ ] Complete source code and GitHub repository URL.
- [ ] MySQL scripts and architecture diagram.
- [ ] Postman collection and OpenAPI verification.
- [ ] Backend and frontend tests.
- [ ] Screenshots (per lab and final).
- [ ] Project documentation.
- [ ] Actual demo recording or live demonstration.
- [ ] Daily practical README and observed outcomes.

## Viva prompts
- REST GET vs POST vs PUT vs DELETE: read, create, replace/update, remove.
- JPA: entity mapping and repository abstraction; Hibernate implements persistence.
- Feign: declarative REST client, with discovery-based load balancing.
- Gateway: shared entry point and routing/authentication.
- Eureka: service registration and discovery.
- JWT: signed token carrying claims; not encryption by default.
- Kafka: broker and topic decouple producer and consumer; events may replay.
- Circuit breaker: prevents repeatedly calling a failing dependency; CLOSED, OPEN, HALF_OPEN.
- React props vs state: external component inputs vs locally managed state.
- Angular DI: services are provided and injected; HttpClient communicates with API.
