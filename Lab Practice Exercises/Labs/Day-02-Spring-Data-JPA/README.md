# Day 02 — Spring Data JPA and database connectivity
**Student:** Chetan

## Objective
Run Database/init.sql as an administrator; use studentdb and MySQL profile. Examine entity, JpaRepository, save/findAll/findById/deleteById. Try repository department, exact-name and marks methods.

## Source
[Open the shared project](../../Backend/monolith)  
Key files: Student.java, StudentRepository.java, StudentService.java, application-mysql.properties. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `Backend` folder (see ../../START_HERE.md for prerequisites):
```powershell
mvn -pl monolith spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

## Verify expected output
GET /students/search?department=CSE; GET /students/exact-name?name=Ananya%20Rao; GET /students/search?minimum=75. Verify rows in Workbench using verification.sql.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
