# Database Schema Documentation
## Book Management System

### 1. Database Overview

**Database Name:** `book_management`  
**Database Management System:** MySQL  
**Storage Engine:** InnoDB  
**Character Set:** utf8mb4  

The Book Management System uses a relational database named `book_management` to store and manage information about books, users, authors, borrowing requests, issued books, and fines.

The database contains 10 tables.

### 2. Database Tables

#### 2.1 users

Stores information about administrators, staff, and students.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| user_id | INT | PK, AUTO_INCREMENT | Unique user ID |
| name | VARCHAR(100) | NOT NULL | User's full name |
| username | VARCHAR(50) | UNIQUE | Username |
| email | VARCHAR(100) | UNIQUE, NOT NULL | User email |
| password | VARCHAR(255) | NOT NULL | User password |
| role | ENUM | NOT NULL | ADMIN, STAFF, STUDENT |

#### 2.2 books

Stores information about available books.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| book_id | INT | PK, AUTO_INCREMENT | Unique book ID |
| title | VARCHAR(200) | NOT NULL | Book title |
| isbn | VARCHAR(50) | UNIQUE | Book ISBN |
| publication_year | INT | - | Publication year |
| quantity | INT | NOT NULL | Total quantity |
| available_quantity | INT | NOT NULL | Available quantity |
| category_id | INT | FK | Category reference |
| book_link | VARCHAR(1000) | - | Book resource link |

#### 2.3 authors

Stores information about book authors.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| author_id | INT | PK, AUTO_INCREMENT | Unique author ID |
| name | VARCHAR(100) | NOT NULL | Author name |
| bio | TEXT | - | Author biography |

#### 2.4 book_authors

Connects books with their respective authors.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| book_id | INT | PK, FK | Book reference |
| author_id | INT | PK, FK | Author reference |

**Primary Key:** (book_id, author_id)

#### 2.5 categories

Stores book categories.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| category_id | INT | PK, AUTO_INCREMENT | Unique category ID |
| name | VARCHAR(100) | UNIQUE, NOT NULL | Category name |

#### 2.6 borrow_requests

Stores student requests for borrowing books.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| request_id | INT | PK, AUTO_INCREMENT | Unique request ID |
| user_id | INT | FK | User reference |
| book_id | INT | FK | Book reference |
| request_date | DATE | - | Request date |
| status | ENUM | - | REQUESTED, ACCEPTED, REJECTED, UNAVAILABLE |

#### 2.7 issue_books

Stores information about issued and returned books.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| issue_id | INT | PK, AUTO_INCREMENT | Unique issue ID |
| user_id | INT | FK | User reference |
| book_id | INT | FK | Book reference |
| issue_date | DATE | NOT NULL | Issue date |
| due_date | DATE | - | Due date |
| return_date | DATE | - | Actual return date |
| status | VARCHAR(20) | - | Issue status |

#### 2.8 fines

Stores fine information related to issued books.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| fine_id | INT | PK, AUTO_INCREMENT | Unique fine ID |
| borrow_id | INT | FK, UNIQUE | Issue reference |
| amount | DECIMAL(10,2) | - | Fine amount |
| paid_status | ENUM | - | PAID, UNPAID |

#### 2.9 members

Stores additional member information.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| member_id | INT | PK, AUTO_INCREMENT | Unique member ID |
| user_id | INT | FK, UNIQUE | User reference |
| phone | VARCHAR(20) | - | Phone number |
| address | VARCHAR(255) | - | Member address |

#### 2.10 borrow_records

Stores borrowing records linked to members and books.

| Column Name | Data Type | Key | Description |
|---|---|---|---|
| borrow_id | INT | PK, AUTO_INCREMENT | Unique borrow ID |
| member_id | INT | FK | Member reference |
| book_id | INT | FK | Book reference |
| borrow_date | DATE | NOT NULL | Borrow date |
| return_date | DATE | - | Return date |
| status | ENUM | - | BORROWED, RETURNED |

---

### 3. Primary Key (PK)

Primary keys uniquely identify each record in a table.

| Table Name | Primary Key |
|---|---|
| users | user_id |
| books | book_id |
| authors | author_id |
| book_authors | book_id, author_id |
| categories | category_id |
| borrow_requests | request_id |
| issue_books | issue_id |
| fines | fine_id |
| members | member_id |
| borrow_records | borrow_id |

### 4. Foreign Key (FK) Relationships

The database uses foreign keys to maintain relationships between tables.

| Child Table | Foreign Key | Referenced Table | Referenced Column |
|---|---|---|---|
| books | category_id | categories | category_id |
| book_authors | book_id | books | book_id |
| book_authors | author_id | authors | author_id |
| borrow_requests | user_id | users | user_id |
| borrow_requests | book_id | books | book_id |
| issue_books | user_id | users | user_id |
| issue_books | book_id | books | book_id |
| fines | borrow_id | issue_books | issue_id |
| members | user_id | users | user_id |
| borrow_records | member_id | members | member_id |
| borrow_records | book_id | books | book_id |

### 5. Database Relationships

The database contains the following relationships:

1. **Categories to Books:** One-to-Many (1:N)
2. **Books to Authors:** Many-to-Many (M:N), implemented through `book_authors`.
3. **Users to Borrow Requests:** One-to-Many (1:N)
4. **Books to Borrow Requests:** One-to-Many (1:N)
5. **Users to Issue Books:** One-to-Many (1:N)
6. **Books to Issue Books:** One-to-Many (1:N)
7. **Issue Books to Fines:** One-to-One (1:1), based on the UNIQUE foreign key.
8. **Users to Members:** One-to-One (1:1), based on the UNIQUE foreign key.
9. **Members to Borrow Records:** One-to-Many (1:N)
10. **Books to Borrow Records:** One-to-Many (1:N)

### 6. Constraints Used

The database uses the following constraints:

- **PRIMARY KEY:** Uniquely identifies each record.
- **FOREIGN KEY:** Maintains relationships between tables.
- **UNIQUE:** Prevents duplicate values in specified columns.
- **NOT NULL:** Ensures required fields contain values.
- **AUTO_INCREMENT:** Automatically generates unique numeric IDs.
- **DEFAULT:** Assigns default values when no value is provided.
- **ENUM:** Restricts a column to predefined values.

### 7. Conclusion

The `book_management` database provides a relational structure for managing books, users, authors, categories, borrowing requests, issued books, members, and fines.

Primary keys, foreign keys, and other database constraints help maintain data integrity and relationships between the tables.