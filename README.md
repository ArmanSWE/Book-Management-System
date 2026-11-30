# 📚 Book Management System

## 1. Project Introduction

The **Book Management System** is a Java-based desktop application developed to manage library operations efficiently. It provides a user-friendly platform for administrators and students to manage books, users, book requests, borrowing activities, returns, and fines.

The application is developed using Java and JavaFX, with MySQL as the database management system.

This project was collaboratively developed by two team members.

## 2. Project Features

### Admin Features
- Admin Login
- Add New Books
- View All Books
- Update Book Information
- Delete Books
- Manage Users
- Manage Book Requests
- Manage Issued Books
- Manage Returned Books
- Manage Fines

### User/Student Features
- User Login
- View Available Books
- Search for Books
- Send Book Requests
- View Borrowing Information
- View Fine Information

### General Features
- User-Friendly Interface
- MySQL Database Connectivity
- Role-Based Access
- Book and User Management
- Data Storage and Management

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application Development |
| JavaFX | Graphical User Interface |
| MySQL | Database Management |
| JDBC | Database Connectivity |
| Maven | Project and Dependency Management |
| Visual Studio Code | Development Environment |
| Git & GitHub | Version Control and Collaboration |

## 4. Database Information

**Database Name:** `book_management`

The project uses MySQL to store and manage application data.

The database SQL file is included in:

```text
database/book_management.sql
```

### Database Setup

1. Open MySQL Workbench.
2. Open the `database/book_management.sql` file.
3. Execute the SQL script.
4. Make sure the `book_management` database and its tables are created successfully.
5. Configure your local database username and password.

**Note:** Back up any existing database before importing the SQL file.

## 5. Installation Instructions

### Requirements

- JDK 26
- MySQL Server
- MySQL Workbench
- Apache Maven
- Visual Studio Code

### Step 1: Clone the Repository

Open the terminal and execute:

```bash
git clone https://github.com/ArmanSWE/Book-Management-System.git
```

### Step 2: Open the Project

Open the cloned project folder in Visual Studio Code.

### Step 3: Configure the Database

1. Open MySQL Workbench.
2. Import the SQL file from `database/book_management.sql`.
3. Configure your local database credentials.
4. Make sure MySQL Server is running.

## 6. How to Run the Project

1. Open the project folder in Visual Studio Code.
2. Make sure the database is configured correctly.
3. Open the terminal in the project root directory.
4. Execute the following Maven command:

```bash
mvn clean javafx:run
```

5. Wait for the application to build and launch.

## 7. Demo Login Information

The following demonstration account is available for testing.

### Admin Account

- **Email:** `admin@gmail.com`
- **Password:** `1234`

**Note:** These are demonstration credentials provided for project testing.

## 8. Team Members & Contributions

This project was collaboratively developed by the following team members.

### 1. Arman Sikder

- **Student ID:** 2255
- **GitHub:** [ArmanSWE](https://github.com/ArmanSWE)

**Contributions:**
- Overall Project Development
- Java Application Development
- Database Connectivity
- Project Integration
- GitHub Repository Management

### 2. Fahim

- **Student ID:** 2376
- **GitHub:** [fahim-205](https://github.com/fahim-205)

**Contributions:**
- Project Development
- Database Design and Management
- SQL Implementation
- Application Testing
- Project Documentation

## 9. GitHub Repository

**Repository Name:** Book Management System

**Repository Link:**  
https://github.com/ArmanSWE/Book-Management-System

Both team members collaborated using this shared GitHub repository.

---

**Project Name:** Book Management System  
**Project Type:** Desktop Application  
**Programming Language:** Java  
**GUI Framework:** JavaFX  
**Database:** MySQL  
**Build Tool:** Maven