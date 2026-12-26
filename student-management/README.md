# Student Management System – Backend

## Project Overview
This project is the backend of a Student Management System developed using Spring Boot and PostgreSQL. It provides REST APIs to perform CRUD (Create, Read, Update, Delete) operations on student records.

## Technologies Used
- Java 21
- Spring Boot 3.5.8
- Spring Data JPA
- PostgreSQL
- Maven
- REST API

## Features
- Add new student records
- Retrieve all students
- Retrieve a student by ID
- Update student information
- Delete student records
- Input validation
- PostgreSQL database integration

## Database Details
- Database Name: `student_management`
- Table Name: `students`

### Student Fields
| Field | Data Type |
|---|---|
| id | BIGINT (Primary Key) |
| full_name | VARCHAR(100) |
| email | VARCHAR(150) |
| course | VARCHAR(100) |
| age | INTEGER |

## REST API Endpoints

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/students` | Create a student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve student by ID |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

## Screenshots

The following screenshots demonstrate the backend implementation and API testing:

1. `backend-server-running` – Spring Boot application running successfully.
2. `post-student-creation` – Creating a student using POST.
3. `get-all-students` – Retrieving all students.
4. `get-student` – Retrieving a student by ID.
5. `put-update-student` – Updating student information.
6. `Delete-student` – Deleting a student record.

## How to Run the Project

### Prerequisites
- Java 21 or later
- PostgreSQL
- Maven

### Configuration
Configure your PostgreSQL database in `src/main/resources/application.properties`.

Set the database password using the `DB_PASSWORD` environment variable.

### Run on Windows

```powershell
$env:DB_PASSWORD = "YOUR_POSTGRES_PASSWORD"
.\mvnw.cmd spring-boot:run
```

### Application URLs
- Backend: `http://localhost:8080`
- Student API: `http://localhost:8080/api/students`

## Project Structure

```text
student-management
 ├── src/main/java
 │    └── com.training.projects.studentmanagement
 │         ├── controller
 │         ├── entity
 │         ├── repository
 │         └── service
 ├── src/main/resources
 │    └── application.properties
 ├── pom.xml
 └── README.md
```

## Author
Student Management System Project