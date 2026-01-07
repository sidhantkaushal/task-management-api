# Task Management REST API

A clean, well-structured **Task Management REST API** built with Spring Boot. This project showcases core backend development practices, including RESTful API design, input validation, JWT-based authentication, database interactions, and layered architecture.

## 🚀 Tech Stack

- **Java 17**
- **Spring Boot 3**
- **Spring Security** (JWT Authentication)
- **Spring Data JPA**
- **Hibernate Validator**
- **Flyway** (Database Migrations)
- **H2 Database** (In-memory, for development and testing)
- **Maven**

## 📦 Key Features

- JWT-based authentication
- User registration and management
- Task CRUD operations with status and priority fields
- Pagination and filtering for task listing
- Comprehensive input validation
- Global exception handling with meaningful error responses
- Database schema migrations via Flyway

## 🔐 Authentication

The API uses **JWT-based authentication**. All endpoints except login require a valid Bearer token in the `Authorization` header.

### Demo Credentials (For Testing Only)
- **Username**: `admin`
- **Password**: `admin123`

> **Note**: Credentials are hardcoded for demonstration purposes in this project.

## 📡 API Endpoints

### Authentication
- `POST /api/auth/login` → Obtain JWT token

### Users
- `POST /api/users` → Register a new user
- `GET /api/users` → List all users (paginated)
- `GET /api/users/{id}` → Retrieve a specific user

### Tasks
- `POST /api/tasks` → Create a new task
- `GET /api/tasks` → List tasks (with pagination and optional filters)
- `GET /api/tasks/{id}` → Retrieve a specific task
- `PUT /api/tasks/{id}` → Full update of a task
- `PATCH /api/tasks/{id}/status` → Update task status only
- `DELETE /api/tasks/{id}` → Delete a task

**Protected endpoints require**:  
`Authorization: Bearer <JWT_TOKEN>`

## 🛠 Setup & Running the Application

### 1. Clone the Repository
```bash
git clone <repository-url>
cd taskmanager
```

### 2. Build the Project
```bash
mvn clean install
```
### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start at: http://localhost:8080

🧪 Testing with Postman

A ready-to-use Postman collection is provided:

Path: postman/Task-Management-API.postman_collection.json

Steps:

Import the collection into Postman

Create an environment with the following variables:

baseUrl → http://localhost:8080

token → (leave empty initially; will be filled after login)

Execute the Login request first to obtain the JWT
Copy the token into the token environment variable
Run other requests as needed


👤 Author:
Sidhant Kaushal