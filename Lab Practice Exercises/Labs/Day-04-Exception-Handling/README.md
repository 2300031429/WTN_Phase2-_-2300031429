# Day 04 — Custom exceptions and validation
**Student:** Chetan

## Objective
Review StudentNotFoundException, DuplicateStudentException, InvalidMarksException, @ControllerAdvice, @ExceptionHandler, @Valid.

## Source
[Open the shared project](../../Backend/monolith)  
Key files: GlobalExceptionHandler.java, StudentRequest.java, StudentService.java. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `Backend` folder (see ../../START_HERE.md for prerequisites):
```powershell
mvn -pl monolith spring-boot:run
```

## Verify expected output
Request nonexistent ID → 404; same email twice → 409; blank name/bad email/marks 101 → 400. InvalidMarksException is also enforced at service boundary; the HTTP layer rejects invalid marks earlier.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
