# CampusFlow — Start here

**Wipro TalentNext | Chetan | Student Management System**

## What to open first

1. Extract the ZIP (right click → Extract All). Do not run projects inside the ZIP.
2. Follow the quick-start commands below.
3. Open the extracted **CampusFlow** folder in VS Code or IntelliJ IDEA.
4. Install prerequisites and follow the relevant lab guide in `Labs/`. Use **one** backend mode at a time because the monolith and Gateway both use port 8080.

## Required software

- JDK 21 (not just a JRE), Maven 3.9+, Node.js 22 LTS or compatible, npm and Git.
- Postman for API exercise; MySQL 8 and Workbench for persistence exercises.
- Docker Desktop optional, simplest way to launch MySQL and Kafka.
- First Maven and npm runs need internet access for third-party dependencies. ZIP intentionally excludes `node_modules` and Maven build output.

PowerShell verification:

```powershell
java -version
javac -version
mvn -version
node -v
npm -v
git --version
docker --version
```

## Quick start — monolith + React

On Windows, use the terminal commands below or the PowerShell scripts in scripts/.

Open a terminal in the project root:

```powershell
cd Backend
mvn -pl monolith spring-boot:run
```

Wait until Spring starts. In another terminal, from the project root:

```powershell
cd Frontend/react-app
npm install
npm run dev
```

Open http://localhost:5173. Practice login: **admin / demo** (local UI-only demonstration, not real security). Swagger: http://localhost:8080/swagger-ui.html. Default backend uses temporary H2, seeded with five fictional students; data resets after stopping the JVM. This is for quick setup; switch to MySQL to satisfy the database lab.

## Angular alternative

Keep the monolith running. In another terminal:

```powershell
cd Frontend/angular-app
npm install
npm start
```

Open http://localhost:4200. The Angular UI integrates with the monolith; it is the Angular training implementation. React is selected for the secure capstone.

## Database lab — MySQL

Option A: install MySQL 8 and execute `Database/init.sql` in Workbench while connected as administrator.

Option B: run `docker compose up -d mysql` in the project root, and wait for a healthy MySQL container.

Then stop the H2 monolith and run:

```powershell
cd Backend
mvn -pl monolith spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

Open Workbench using local host 3306, user `campus`, password `campus_dev_password`, schema `studentdb`. Run the relevant statements in `Database/verification.sql`. Do not expose the provided demo credentials to the internet.

## Complete microservice capstone

See [Documentation/CAPSTONE_RUNBOOK.md](Documentation/CAPSTONE_RUNBOOK.md). The capstone reuses Student, Course and Marks Services, API Gateway and Eureka. It adds JWT, Kafka and Resilience4J. Use that runbook rather than starting the monolith at the same time.

## Daily lab submission

1. Follow the individual guide in `Labs/`.
2. Implement/understand the exercise, run the command, verify expected behavior.
3. Capture real screenshots and put them in the guide's `screenshots/` folder.
4. Record actual observations in that README; don't claim results that have not been tested.
5. Commit your work to your GitHub repository.

**Note:** This ZIP is source and lab guidance. It is not a GitHub upload, not deployed, and does not contain fabricated lab execution screenshots or marks. Read `Documentation/VALIDATION.md` for actual package checks.
