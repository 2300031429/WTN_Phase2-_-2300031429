# Validation report

Package checks completed during creation. These are actual checks of the supplied source, not college submission evidence.

| Area | Result |
| --- | --- |
| REST basics Java module | Compiled successfully |
| Monolith Java module | Compiled; 6 tests passed (5 unit, 1 MockMvc integration) |
| Student Service | Compiled; 5 unit tests passed |
| Course Service | Compiled successfully |
| Marks Service | Compiled successfully |
| Eureka server | Compiled successfully |
| API Gateway | Compiled successfully |
| React/Vite | Production build succeeded |
| Angular | Production build succeeded |
| TypeScript | Compiled and executed; printed total 258, average 86 |
| Node HTTP | Started server, checked GET /students and /students/stream (HTTP 200 with JSON) |
| JSON/XML manifests | Parsed 13 JSON files and 8 Maven POMs |
| Offline preview JavaScript | Syntax checked |

**Backend test environment:** Maven 3.9.9 and Java 21 runtime. The normal javac executable was unavailable, so validation used a temporary Maven POM configured with the Eclipse Java compiler for JDK 21. The supplied POMs use standard Maven and a local JDK 21. An initial demo seed variable collision was corrected, and Mockito's subclass mock maker was configured to avoid JVM agent-attachment problems. The corrected monolith and microservice test runs succeeded with zero failures or errors.

**Not yet verified:** live full microservice stack, MySQL persistence, Kafka broker/producer/consumer, actual Eureka discovery and gateway JWT flows, circuit-breaker transitions, Windows launch scripts and visual browser interaction. Docker/MySQL/Kafka were not available in the validation environment; the local Chromium launcher lacked its executable. Frontend builds prove compilation, not browser/end-to-end integration. Perform the runbook on your computer and collect real screenshots.

Use H2 quick start first. Then switch to MySQL and run the secure capstone with Kafka. The implementation is local educational code, not production hardened.
