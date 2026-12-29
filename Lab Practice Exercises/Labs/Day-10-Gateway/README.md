# Day 10 — Spring Cloud Gateway
**Student:** Chetan

## Objective
Review lb:// routes, StripPrefix and port 8080. Stop monolith before launching.

## Source
[Open the shared project](../../Backend/api-gateway)  
Key files: application.yml. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `project root` folder (see ../../START_HERE.md for prerequisites):
```powershell
powershell -ExecutionPolicy Bypass -File scripts/Start-Microservices.ps1
```

## Verify expected output
Compare direct :8081/students and gateway :8080/api/students. Test /api/courses and /api/marks.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
