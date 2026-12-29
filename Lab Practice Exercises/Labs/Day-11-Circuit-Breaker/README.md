# Day 11 — Resilience4J circuit breaker
**Student:** Chetan

## Objective
Study @CircuitBreaker, five-call window, 50% failure threshold, 10s wait and fallback.

## Source
[Open the shared project](../../Backend/student-service)  
Key files: CourseLookup.java, application.properties. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `project root` folder (see ../../START_HERE.md for prerequisites):
```powershell
powershell -ExecutionPolicy Bypass -File scripts/Start-Microservices.ps1
```

## Verify expected output
Stop Course Service; repeatedly call /students/course-catalog; inspect /actuator/circuitbreakers, /actuator/circuitbreakerevents; restart after waiting and observe state recovery.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
