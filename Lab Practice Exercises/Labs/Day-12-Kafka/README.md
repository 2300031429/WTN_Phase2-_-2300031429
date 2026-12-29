# Day 12 — Event-driven microservices
**Student:** Chetan

## Objective
Start Kafka with docker compose up -d kafka; create student-events topic (runbook). Register student, inspect producer and consumer.

## Source
[Open the shared project](../../Backend)  
Key files: student-service/RegistrationPublisher.java, marks-service/EventConsumer.java, Notification.java. Backend Java classes are under src/main/java/com/campusflow/<module>; tests under src/test/java.

## Execute
From the `project root` folder (see ../../START_HERE.md for prerequisites):
```powershell
powershell -ExecutionPolicy Bypass -File scripts/Start-Microservices.ps1 -Kafka
```

## Verify expected output
POST gateway /api/students; GET /api/marks/notifications; check real producer/consumer logs and topic.

## Capture evidence
- Screenshot of source or implementation.
- Screenshot proving actual command/API/UI output.
- Screenshot showing any required database or test verification.
Save the actual captures in screenshots/ and record your observations.

**Observed output:** _Fill after execution._

**Viva:** What concept does this exercise demonstrate? Which source file implements it? How did you verify it?

Evaluation: implementation 4; successful execution 2; output/screenshots 1; understanding 2; GitHub 1 (total 10).
