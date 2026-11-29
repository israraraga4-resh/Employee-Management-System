# Employee Management System
## Run on Windows using VS Code and MySQL Workbench
1. Install JDK 17 or 21, Apache Maven 3.9+, VS Code with Extension Pack for Java, MySQL Server 8 and MySQL Workbench. Workbench is a client; MySQL Server must be running. Verify `java -version` and `mvn -version` in a new terminal.
2. Extract the ZIP and open the EmployeeManagement folder in VS Code (the folder containing pom.xml).
3. Open Workbench, connect to your local MySQL server, open database/schema.sql and execute all statements using the lightning button. Optionally execute database/sample_data.sql once to add demo records.
4. Open src/main/resources/application.properties. Replace CHANGE_ME with your MySQL password, and root with your username if different. Change port 3306 if needed. Alternatively in PowerShell set `$env:DB_PASSWORD='your_password'` and `$env:DB_USER='root'` before running Maven. Do not share your real password.
5. In the VS Code terminal run `mvn spring-boot:run`. First run requires internet to download dependencies. Wait for the application startup message.
6. Open http://localhost:8080 in your browser. No Live Server or Node.js required. Stop with Ctrl+C.
7. In Workbench run `USE employee_db; SELECT * FROM Employee;` to see persisted records.

## Architecture
Browser (static HTML/CSS/JS) -> EmployeeController (REST) -> EmployeeService / EmployeeServiceImpl (business rules) -> EmployeeRepository / Employee (JPA) -> MySQL Employee table. EmployeeDTO transfers data; ApiErrors handles validation and missing records. Java Long IDs map to the specified MySQL INT column.

## API tests (browser for GET; Postman for other methods)
Base URL: http://localhost:8080/api/v1/employees

| Method | Relative path | Expected status |
|---|---|---|
| POST | / | 201 |
| GET | / | 200 |
| GET | /1 | 200 if present |
| PUT | /1 | 200 if present |
| DELETE | /1 | 204 if present |
| GET | /reports/prefix?letter=A | 200 |
| GET | /reports/experience?years=3 | 200 |
| GET | /reports/salary?minSalary=50000 | 200 |

For POST and PUT use the base URL without trailing slash for POST, and /1 for PUT, Content-Type application/json, and body:
```json
{"empName":"Asha Rao","doj":"2020-05-10","gender":"Female","bsalary":55000.00}
```
Use the returned empNo for update/get/delete. Experience uses strictly before today's date minus years, as required by the repository signature. Salary uses greater than or equal. Invalid data returns 400; missing employee returns 404.

## Demo checklist
Add employee, refresh page, check Workbench record, edit, search by ID, run all three reports, delete, check database. Try blank name, future date and zero salary. This is a local educational app without authentication; do not deploy publicly as-is.

## Troubleshooting
- mvn not recognized: install Maven and add its bin folder to PATH; reopen VS Code.
- Access denied: verify MySQL username/password in Workbench and application.properties.
- Communications link failure: start MySQL Server and verify port.
- Table missing: run schema.sql on the same MySQL instance.
- Port 8080 occupied: change server.port and open the new port in your browser.

## Advanced PeopleDesk edition
The frontend is served by Spring Boot at http://localhost:8080. Overview shows live metrics and gender/salary distribution. Employees provides profile dialogs, CRUD, search, gender/salary/tenure filters, sorting, pagination and CSV export of all matching rows. Reports calls the original REST endpoints; experience report uses the prescribed strict before-cutoff query, whereas the local tenure filter uses completed years. Theme preference is stored locally. Bootstrap 5.3.6 is bundled locally; no Node.js required. Payroll assumes basic salary is monthly. This is a local demonstration application, not an authenticated production HR system.

## PeopleDesk Pro upgrade
Existing MySQL schema and REST backend are unchanged. Copy your existing local database credentials into application.properties. Stop the old server before starting this version. New frontend features: color palettes, gradient cards, experience chart, annualized payroll, top earners, upcoming anniversaries, salary simulator, printable filtered reports, refresh and clear filters. Simulator does not modify salaries. Bootstrap is bundled in the rubric edition.

## Rubric edition
Open PeopleDeskRubric (pom.xml). Bootstrap grid and modals, structured JSON errors and URLSearchParams are included. Keep the default password placeholder in the tracked configuration; set `$env:DB_PASSWORD` locally before starting Maven. See docs for viva, GitHub and live tests. Existing database is reused.

## Live Demo

[Employee Management System - Live Website](https://employee-management-system-production-e43a08ed.up.railway.app)

### Deployment Details
- Hosting: Railway
- Backend: Spring Boot
- Database: Cloud MySQL
- Java Version: 21
- Status: Successfully deployed and tested

All CRUD operations, reports, and validation features are working successfully.

