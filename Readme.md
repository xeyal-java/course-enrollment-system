# Course Enrollment Approval System

This project is a high-performance and reliable backend system designed to manage university students' enrollment in elective courses.

## 🚀 Technologies

* **Java 17**
* **Spring Boot 4.0.6**
* **PostgreSQL**
* **Liquibase** (Database Migration)
* **Docker & Docker Compose**

## 🛠️ Key Features

* **Secure Authentication:** User authentication using the BCrypt hashing algorithm.
* **Business Logic:** GPA requirement validation, prerequisite course verification, and dynamic course capacity management.
* **Transaction Management:** `@Transactional` support to ensure data consistency and integrity.
* **Exception Handling:** Proper error handling with appropriate HTTP status codes (200, 401, 403, 404, 409).

## 📋 Endpoint

`POST /courses/{courseId}/enroll`

**Request Body:**

```json
{
  "email": "user@example.com",
  "password": "yourpassword"
}
```
