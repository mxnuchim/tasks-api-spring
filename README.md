# 📝 Tasks API - Robust Task Management System

![Project Status](https://img.shields.io/badge/Status-Active-success)
![Java Version](https://img.shields.io/badge/Java-17%2B-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![License](https://img.shields.io/badge/License-MIT-blue)

> **A professional-grade RESTful API built with Spring Boot 3, demonstrating clean architecture, transactional integrity, and comprehensive error handling.**

---

## 📖 About The Project

**Tasks API** is a backend service designed to manage Todo lists and individual tasks effectively. It was built to demonstrate modern backend development practices using the **Spring Ecosystem**.

Unlike simple "Hello World" tutorials, this project implements production-ready patterns:
* **Fail-Fast Validations:** Robust input checking that prevents bad data from ever reaching the database.
* **Transactional Integrity:** Using `@Transactional` to ensure data consistency across complex operations.
* **Global Exception Handling:** Transforming Java runtime errors into clean, readable HTTP 404/400 JSON responses.
* **DTO Pattern:** Strict separation between Internal Entities and External API representations.

This project serves as a reference implementation for building scalable and maintainable REST APIs.

---

## 🚀 Key Features

* **Task List Management:** Create, Read, Update, and Delete (CRUD) groups of tasks.
* **Task Management:** Full CRUD operations for individual tasks nested within lists.
* **Smart Updates (PATCH):** Supports partial updates (e.g., only changing a task's status without overwriting the title).
* **Hierarchical Security:** Ensures operations on a task are only permitted if the task belongs to the specified list ID.
* **Standardized API Responses:** All endpoints return a consistent JSON structure wrapped in an `ApiResponse` object.

---

## 🛠️ Tech Stack

| Component | Technology |
| :--- | :--- |
| **Language** | Java 17+ |
| **Framework** | Spring Boot 3 |
| **Database** | H2 (Dev) / PostgreSQL (Prod) |
| **ORM** | Hibernate / Spring Data JPA |
| **Build Tool** | Maven |
| **Object Mapping** | MapStruct / ModelMapper (Custom Implementation) |
| **Utilities** | Lombok, SLF4J |

---

## 🏗️ Architecture

The application follows a layered architecture to ensure separation of concerns:

1.  **Controller Layer (`/controllers`):** Handles HTTP requests, parses DTOs, and manages API responses.
2.  **Service Layer (`/services`):** Contains business logic, validation rules, and transaction boundaries (`@Transactional`).
3.  **Repository Layer (`/repositories`):** Interfaces with the database using Spring Data JPA.
4.  **Domain Layer (`/domain`):** Contains JPA Entities, DTOs, and custom Exceptions.

---

## 🔌 API Endpoints

### 📂 Task Lists

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/task-lists` | Fetch all task lists |
| `POST` | `/task-lists` | Create a new task list |
| `GET` | `/task-lists/{id}` | Get a specific task list |
| `PATCH` | `/task-lists/{id}` | Update task list details |
| `DELETE` | `/task-lists/{id}` | Delete a task list |

### ✅ Tasks

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/task-lists/{listId}/tasks` | Fetch all tasks in a list |
| `POST` | `/task-lists/{listId}/tasks` | Create a new task |
| `GET` | `/task-lists/{listId}/tasks/{taskId}` | Get a specific task |
| `PATCH` | `/task-lists/{listId}/tasks/{taskId}` | Update task (Status, Priority, etc.) |
| `DELETE` | `/task-lists/{listId}/tasks/{taskId}` | Delete a specific task |

---

## 💻 Getting Started

### Prerequisites
* JDK 17 or higher installed.
* Maven installed.
* A preferred IDE (IntelliJ IDEA, Eclipse, VS Code).

### Installation

1.  **Clone the repository**
    ```bash
    git clone [https://github.com/mxnuchim/tasks-api-spring.git](https://github.com/mxnuchim/tasks-api-spring.git)
    cd tasks-api
    ```

2.  **Configure Database**
    * The project uses H2 (In-Memory) by default for development. No setup required.
    * *Optional:* Configure `application.properties` to connect to PostgreSQL.

3.  **Run the Application**
    ```bash
    mvn spring-boot:run
    ```

4.  **Test the Endpoints**
    The API will be available at `http://localhost:8080`.

---

## 🧪 JSON Example (Task Object)

Here is an example of the payload used to create a new task:

```json
{
  "title": "Finish Portfolio Project",
  "description": "Write the README and deploy the backend.",
  "dueDate": "2023-12-31T23:59:00",
  "priority": "HIGH",
  "status": "OPEN"
}