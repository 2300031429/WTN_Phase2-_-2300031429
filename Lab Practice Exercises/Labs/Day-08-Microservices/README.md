# Day 08 — Convert monolith into microservices
**Student:** Chetan

## Objective
Run Student, Course, Marks Services separately. Use individual Maven commands or launch script (unsecured lab mode) and separate mysql schema profile if required.

## Source
[Open the shared project](../../Backend)  
Key files: student-service/, course-service/, marks-service/. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `project root` folder (see ../../START_HERE.md for prerequisites):
```powershell
powershell -ExecutionPolicy Bypass -File scripts/Start-Microservices.ps1
```

## Verify expected output
GET http://localhost:8081/students; :8082/courses; :8083/marks. Demonstrate respective CRUD endpoints.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
