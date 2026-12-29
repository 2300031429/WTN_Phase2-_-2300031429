# GenAI, testing and debugging

Complete Day 13 and capstone testing by capturing your own evidence.

## Model-assisted prompts and verification
1. "Generate positive and negative REST API test cases for POST /students, including duplicate email and marks outside 0–100." Compare against actual validation. Run the Postman collection or MockMvc.
2. "Explain this Spring Boot stack trace and suggest a minimal fix." Paste your actual error, not any passwords or tokens. Verify the cause before making a change.
3. "Write SQL for students scoring above 75, pagination and average marks per department." Review `Database/verification.sql`, execute against your lab schema, compare observed output.
4. "Review StudentService.java for duplicate handling, transactional boundaries and null input." Check the source and note which suggestion you adopted.
5. "Describe the APIs from StudentController and identify expected status codes." Confirm with generated Swagger/OpenAPI, not the model alone.

## Testing commands

From Backend:
```powershell
mvn -pl monolith test
mvn -pl student-service test
mvn test
```
Unit tests use @Mock, @InjectMocks, when, thenReturn and verify. Monolith integration test uses MockMvc and H2 to exercise create/get/update/delete, invalid payload, duplicate email and not found.

From Frontend/react-app: `npm run build`. Test form fields, invalid email and roll number, invalid marks, empty results, loading, error, sort, routing, login and access restrictions manually. Repeat Angular build/validation.

| Test | Expected | Observed (fill after run) |
| --- | --- | --- |
| POST valid student | 201 | |
| GET created ID | 200 | |
| POST duplicate email | 409 | |
| marks >100 | 400 | |
| GET missing ID | 404 | |
| DELETE created ID | 204 | |
| GET without JWT in secure profile | 401 | |
| Student role writes | 403 | |
| Admin writes valid record | 201 | |
| Course service unavailable | fallback response | |
| Kafka registration event | notification appears | |

## Evidence
Use real screenshots of Maven results, API output, MySQL, Swagger, Eureka and UI. Do not substitute the offline preview or this table for actual execution. Write the error observed, fix applied and test re-run.
