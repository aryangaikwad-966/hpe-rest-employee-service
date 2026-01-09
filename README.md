


# HPE REST Employee Service

A simple RESTful web service built using **Java Spring Boot** as part of the **HPE Software Engineering Virtual Internship**.  
This application manages employee data and supports HTTP **GET** and **POST** operations.

---

## 🚀 Features

- Retrieve all employees (`GET /employees`)
- Add a new employee using JSON (`POST /employees`)
- In-memory data storage (no database)
- Unit tests using **JUnit 5** and **MockMvc**

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3.2.1
- Maven
- JUnit 5
- MockMvc

---

## 📁 Project Structure
---
```json
src
├── main
│   └── java
│       ├── Employee.java
│       ├── Employees.java
│       ├── EmployeeManager.java
│       ├── EmployeeController.java
│       └── RestServiceApplication.java
└── test
└── java
└── EmployeeControllerTest.java
```
---

## 🔗 API Endpoints

### ▶ Get All Employees
**GET**

http://localhost:8080/employees

**Response**
```json
{
  "employees": [
    {
      "employee_id": "E001",
      "first_name": "Aryan",
      "last_name": "Gaikwad",
      "email": "aryan@hpe.com",
      "title": "Software Intern"
    }
  ]
}

```
---

## ▶ Add New Employee

POST

http://localhost:8080/employees

Request Body

{
  "employee_id": "E100",
  "first_name": "Test",
  "last_name": "User",
  "email": "test@hpe.com",
  "title": "QA Engineer"
}

Response

Employee added successfully


---

## ▶ How to Run the Project

1️⃣ Build the project

mvn clean package

2️⃣ Run the application

java -jar target/restservice-0.0.1-SNAPSHOT.jar


---

## 🧪 Run Unit Tests

mvn test


---

📌 Notes
	•	No database is used (data is stored in memory)
	•	Designed for learning REST APIs and Spring Boot fundamentals
	•	Built as part of HPE Virtual Internship – Task 1 to Task 4

---

## 👤 Author 

Aryan Gaikwad
Software Engineering Intern (HPE – Virtual)

---

