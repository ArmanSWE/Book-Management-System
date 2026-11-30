# Project Architecture
## Book Management System

### 1. Introduction
The Book Management System is a desktop-based application developed using Java, JavaFX, and MySQL. It follows a structured design to manage books, users, borrowing requests, returns, and fines.

### 2. Technologies Used
- Java: Main programming language.
- JavaFX: Graphical User Interface (GUI).
- MySQL: Relational database management system.
- JDBC: Database connectivity.
- Maven: Project build and dependency management.
- Visual Studio Code: Development environment.

### 3. System Architecture

The application follows a layered architecture consisting of three main layers:

#### 3.1 Presentation Layer
- Provides the graphical user interface.
- Displays login screens and dashboards.
- Accepts input from Admin and Students.
- Shows books, requests, and borrowing information.

#### 3.2 Application Logic Layer
- Processes user actions.
- Handles login validation.
- Manages book operations.
- Processes borrowing requests and returns.
- Controls application workflows.

#### 3.3 Database Layer
- Stores application data in MySQL.
- Manages users, books, borrowing records, requests, and fines.
- Executes SQL queries through JDBC.

### 4. Database Connectivity

The application uses JDBC to connect Java with the MySQL database.

The database connection is managed through the database connection component. SQL queries are used to retrieve, insert, update, and delete records.

### 5. Main System Modules

- Authentication Module
- User Management Module
- Book Management Module
- Book Request Module
- Issue Management Module
- Return Management Module
- Fine Management Module

### 6. Application Workflow

1. The user opens the application.
2. The user enters login credentials.
3. The system validates the credentials using the database.
4. The appropriate dashboard opens based on the user's role.
5. The user performs permitted operations.
6. The application communicates with MySQL to store or retrieve information.

### 7. Security and Configuration

- Database credentials are managed through environment variables.
- Database operations use JDBC.
- User access is controlled according to application roles.
- Sensitive configuration files are excluded from GitHub using `.gitignore`.

### 8. Conclusion

The architecture separates the user interface, application operations, and database management into logical layers. This structure makes the Book Management System easier to understand, maintain, and extend.