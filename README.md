# Proper GitHub Upload & Documentation

**Project Name:** PeopleDesk – Employee Management System

## 1. GitHub Repository Submission

The PeopleDesk Employee Management System is developed using Java, Spring Boot, MySQL, HTML, CSS, JavaScript and Bootstrap. The project contains complete application source files, database scripts, configuration files and supporting documentation for GitHub submission.

**GitHub Repository Link:** [https://github.com/israraraga4-resh/Employee-Management-System]

## 2. Clean GitHub Repository Structure

The project follows an organized repository structure containing the following files and directories:

- **src/main/java:** Java source code, controllers, services, repositories and entity classes.
- **src/main/resources:** Application configuration and frontend resources.
- **database:** MySQL schema and sample data scripts.
- **docs:** API documentation, testing instructions and execution screenshots.
- **pom.xml:** Maven dependencies and project configuration.
- **README.md:** Complete project documentation.
- **.gitignore:** Rules for excluding unnecessary files.

The .gitignore file excludes unnecessary build artifacts, log files, environment files and local configuration files. The generated target directory must not be included in the GitHub submission.

## 3. Secure Configuration and Secret Management

Database credentials are managed using environment variables to prevent sensitive information from being exposed in the GitHub repository.

The application.properties file contains the following configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db?connectionTimeZone=LOCAL
spring.datasource.username=${DB_USER:root}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=none
spring.jpa.open-in-view=false
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
server.port=8080
```

This configuration enables connectivity between the Spring Boot application and the MySQL database when valid credentials are supplied.

## 4. Meaningful Git Commit History

The Git commit history should reflect the different stages of project development. The following commit messages describe the major development activities:

- Initial Spring Boot project setup.
- Implemented employee entity and repository.
- Developed employee CRUD operations.
- Integrated MySQL database.
- Implemented employee report generation.
- Designed responsive PeopleDesk frontend.
- Added input validation and exception handling.
- Updated README.md and API documentation.
- Added application execution and database screenshots.
- Final project submission.

Meaningful commit messages improve project traceability, version control and maintainability.

## 5. Complete README.md Documentation

The README.md file provides detailed information about the project, its features, installation requirements, database configuration, execution procedures and REST API endpoints.

### 5.1 Software Requirements

- Java JDK 17 or 21
- Spring Boot
- Apache Maven 3.9+
- MySQL Server 8
- MySQL Workbench
- Visual Studio Code
- Web Browser

### 5.2 Project Setup and Execution

1. Clone or download the project from GitHub.
2. Open the project folder in Visual Studio Code.
3. Start MySQL Server and open MySQL Workbench.
4. Execute the database/schema.sql file to create the database and employee table.
5. Execute database/sample_data.sql to insert sample employee records, if required.
6. Configure the database username and password using environment variables.
7. Execute the following commands in the PowerShell terminal:

```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="your_mysql_password"
mvn spring-boot:run
```

8. Open the application using the following URL:

http://localhost:8080

### 5.3 REST API Endpoints

**Base URL:** http://localhost:8080/api/v1/employees

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/employees | Add a new employee |
| GET | /api/v1/employees | Retrieve all employees |
| GET | /api/v1/employees/{empNo} | Retrieve employee by ID |
| PUT | /api/v1/employees/{empNo} | Update employee details |
| DELETE | /api/v1/employees/{empNo} | Delete employee |
| GET | /api/v1/employees/reports/prefix?letter=A | Generate name prefix report |
| GET | /api/v1/employees/reports/experience?years=3 | Generate experience report |
| GET | /api/v1/employees/reports/salary?minSalary=50000 | Generate salary report |

## 6. Execution Artifacts and Database Verification

The project provides employee management functionalities, including adding, viewing, updating, searching and deleting employee records. It also supports employee report generation based on name prefix, work experience and basic salary.

The following SQL commands can be executed in MySQL Workbench to verify employee records stored in the database:

```sql
USE employee_db;
SELECT * FROM Employee;
```

Application execution screenshots, database records and report outputs should be stored in the docs/screenshots directory and referenced in README.md to provide verifiable evidence of successful project execution.

## 7. Rubric Compliance

| Assessment Criteria | Implementation / Evidence |
|---|---|
| GitHub submission | Repository link to be provided |
| Complete source files | Java, HTML, CSS and JavaScript |
| Clean repository | Organized project structure and .gitignore |
| No unnecessary build artifacts | Exclude target directory |
| No exposed secrets | Environment-based database credentials |
| Meaningful commit history | Development commits to be verified |
| Working application.properties | MySQL and Spring Boot configuration provided |
| Complete README.md | Project description, setup and execution instructions |
| API documentation | CRUD and report endpoints documented |
| Live execution screenshots | Application output evidence |
| Database screenshots | MySQL Workbench output |
| Report screenshots | Name prefix, experience and salary reports |

**Target Assessment Level:** Excellent


## 8. Conclusion

The PeopleDesk Employee Management System contains a structured source code organization, secure database configuration, detailed README.md documentation and REST API endpoint documentation. A clean GitHub submission with meaningful commit history and verifiable screenshots of live application execution, database records and report outputs will demonstrate compliance with all the specified GitHub upload and documentation rubric requirements.

## 9. Execution and Output Screenshots

## Output 1 

<img width="1910" height="962" alt="dashboard" src="https://github.com/user-attachments/assets/ba400ecd-551b-4364-860a-8c00502209a2" />

## Output 2

<img width="1917" height="967" alt="add employee" src="https://github.com/user-attachments/assets/6081db3f-f9e4-4ecd-8095-5331df418d3b" />

## Output 3

<img width="1917" height="962" alt="employee directory" src="https://github.com/user-attachments/assets/d83a45ea-12c3-497f-8897-b2dd8d54dbfc" />

## Output 4

<img width="1917" height="972" alt="report interface" src="https://github.com/user-attachments/assets/3b05d87c-2961-4c82-be94-a1a47b2a950f" />

## Output 5

<img width="1815" height="942" alt="edit employee" src="https://github.com/user-attachments/assets/c671fb81-af09-4d02-8d3f-c84d0cef9670" />

## Output 6

<img width="1797" height="941" alt="view employee" src="https://github.com/user-attachments/assets/c587a349-fc8e-4b8f-b2e5-563a513dfedb" />

## Output 7

<img width="1830" height="932" alt="Delete employee" src="https://github.com/user-attachments/assets/25ae7579-d275-4cc3-af93-f57d799cb878" />


## Live Cloud Deployment

[Employee Management System - Live Website](https://employee-management-system-2005.up.railway.app)
