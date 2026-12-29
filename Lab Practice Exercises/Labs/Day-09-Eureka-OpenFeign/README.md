# Day 09 — Discovery and service communication
**Student:** Chetan

## Objective
Start Eureka, then services. Review @EnableEurekaServer, @FeignClient, Spring Cloud LoadBalancer and discovery configurations.

## Source
[Open the shared project](../../Backend)  
Key files: eureka-server/, student-service/CourseClient.java, CourseLookup.java. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `project root` folder (see ../../START_HERE.md for prerequisites):
```powershell
powershell -ExecutionPolicy Bypass -File scripts/Start-Microservices.ps1
```

## Verify expected output
Inspect http://localhost:8761; GET http://localhost:8081/students/course-catalog should return available=true once discovery is ready.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
