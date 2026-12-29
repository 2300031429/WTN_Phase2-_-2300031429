# Day 07 — Monolithic architecture
**Student:** Chetan

## Objective
Explore Student, Course, Mark and Department modules in one Spring Boot project. Use ARCHITECTURE.md for diagram and explanation.

## Source
[Open the shared project](../../Backend/monolith)  
Key files: StudentController.java, CourseController.java, MarkController.java, DepartmentController.java. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `Backend` folder (see ../../START_HERE.md for prerequisites):
```powershell
mvn -pl monolith spring-boot:run
```

## Verify expected output
Show /students, /courses, /marks, /departments through one port; explain shared JVM and schema vs independent deployment.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
