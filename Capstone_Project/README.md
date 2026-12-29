# ExamFlow8080
One application URL http://localhost:8080 for React, REST endpoints and /health.
Authentication, questions, exams, assessment, results and notifications run as six internal modules in one Spring Boot process. This is a modular monolith. If your assignment requires independently deployed microservices, keep the original version for that requirement.

## Windows, Eclipse and VS Code
1. Stop earlier ExamFlow Java runs and Vite. Keep MySQL running. Use your existing examflow database on localhost:3306. Back it up before testing. On a fresh installation run database/setup.sql in MySQL Workbench. Never run both editions on the same database concurrently. Expired attempts are processed automatically on startup.
2. In VS Code open Frontend. In a terminal run npm install then npm run build with Node 22. This writes the React bundle to Backend/src/main/resources/static. No separate frontend server is needed. Rebuild after changes.
3. In Eclipse use File > Import > Maven > Existing Maven Projects and choose the new Backend folder. Use JDK 17 or 21. Select the new examflow8080 project and press F5. Check src/main/resources/static/index.html exists.
4. Run > Run Configurations > Java Application > New. Project examflow8080, main class exam.Boot. Leave program arguments empty. Under Environment > Add set DB_PASSWORD to your local MySQL password. DB_USER defaults to root. Apply and Run once.
5. After Started Boot, visit http://localhost:8080 and choose Faculty demo then Sign in. Click Create demo exam. Use Student demo in a private window to answer and submit. Refresh Results on the faculty side.
6. If /health works but / gives 404, rebuild React, refresh Eclipse, Project > Clean and restart. If 8080 is occupied stop the previous app using that port. If login fails after restarting the backend, sign out and sign back in.
Alternative Windows launcher with JDK, Maven and npm on PATH: run START_WINDOWS.bat instead of Eclipse.

## Local demo
faculty@exam.com / Faculty123!
student@exam.com / Student123!
admin@exam.com / Admin123!
MCQs are automatically scored. Programming answers are graded by faculty. Test only with sample data. The optional py scripts/smoke_test.py creates records on a running app, so use a fresh test database.
