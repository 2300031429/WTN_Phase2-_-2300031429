# Day 03 — Pagination, sorting, relationships and JPQL
**Student:** Chetan

## Objective
Try pagination and sorting, create relationships through API and inspect JPQL.

## Source
[Open the shared project](../../Backend/monolith)  
Key files: StudentRepository.java, RelationshipController.java, Student.java, Address.java, Department.java, Course.java. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `Backend` folder (see ../../START_HERE.md for prerequisites):
```powershell
mvn -pl monolith spring-boot:run
```

## Verify expected output
GET /students/page?page=0&size=2&sort=studentName&direction=asc; repeat marks/desc. GET /students/search?department=CSE&minimum=75. PUT /students/1/address with street/city/postalCode, PUT /students/1/department/1, PUT /students/1/courses/1. Inspect join table.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
