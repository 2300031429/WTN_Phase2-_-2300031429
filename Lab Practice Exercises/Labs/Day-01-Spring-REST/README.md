# Day 01 — Spring REST API fundamentals
**Student:** Chetan

## Objective
Implement Student and StudentController; run all five CRUD methods in Postman at port 8070.

## Source
[Open the shared project](../../Backend/rest-basics)  
Key files: Student.java, StudentController.java. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `Backend` folder (see ../../START_HERE.md for prerequisites):
```powershell
mvn -pl rest-basics spring-boot:run
```

## Verify expected output
POST /students with a valid Student body → 201; use its studentId for GET, PUT, DELETE; then GET → 404. This version uses an in-memory map.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
