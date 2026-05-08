# 📚 Library Management System Desktop Application

A complete **Java Desktop Application** for managing library operations including book management, member management, borrowing & returning system, reporting, authentication, and database integration using **Java Swing**, **JDBC**, and **MySQL**.

---

# 🏛️ Project Overview

The **Library Management System** is a desktop-based application developed to automate the management of library operations. It provides an easy-to-use graphical interface for librarians and administrators to manage books, members, transactions, reports, and overdue tracking.

This project demonstrates:
- Java GUI Development using Swing
- JDBC Database Connectivity
- CRUD Operations
- Object-Oriented Programming
- Exception Handling
- File Structure Management
- Authentication System
- Reporting & Analytics

---

# 🚀 Features

## 📚 Book Management
- Add new books
- Update book details
- Delete books
- Search books by:
    - Title
    - Author
    - ISBN
    - Genre
- View available stock

## 👥 Member Management
- Register new members
- Edit member information
- Delete members
- Track active/inactive members

## 🔄 Borrow & Return System
- Borrow books
- Return books
- Due date tracking
- Overdue calculation
- Fine management support

## 🔍 Advanced Search
- Multi-criteria searching
- Real-time filtering
- Search history

## 📊 Reporting System
- Most popular books
- Overdue books report
- Member activity report
- Daily transactions analytics

## 🔐 Authentication System
- Admin login
- User authorization
- Role-based access

## ⚠️ Validation & Error Handling
- Form validation
- Database exception handling
- User-friendly error messages

## 🧪 Testing
- Unit testing for core modules
- DAO testing
- Validation testing

---

# 🛠️ Technologies Used

| Technology | Purpose |
|------------|----------|
| Java | Core Programming Language |
| Swing | GUI Development |
| JDBC | Database Connectivity |
| MySQL | Database Management |
| JUnit | Unit Testing |
| Maven/Gradle | Build Tool |
| IntelliJ IDEA / Eclipse | Development IDE |

---

# 📂 Project Structure

```bash
Library_Management_System/
│
├── src/
│   └── com/library/
│       ├── model/
│       │   ├── Book.java
│       │   ├── Member.java
│       │   └── Transaction.java
│       │
│       ├── dao/
│       │   ├── BookDAO.java
│       │   ├── MemberDAO.java
│       │   └── TransactionDAO.java
│       │
│       ├── gui/
│       │   ├── MainFrame.java
│       │   ├── DashboardPanel.java
│       │   ├── BookPanel.java
│       │   ├── MemberPanel.java
│       │   ├── TransactionPanel.java
│       │   └── ReportPanel.java
│       │
│       ├── service/
│       │   ├── LibraryService.java
│       │   └── ReportService.java
│       │
│       ├── util/
│       │   ├── DatabaseConnection.java
│       │   ├── ValidationUtils.java
│       │   └── Constants.java
│       │
│       └── Main.java
│
├── database/
│   └── library_db.sql
│
├── tests/
│   ├── BookDAOTest.java
│   ├── MemberDAOTest.java
│   └── ValidationTest.java
│
├── docs/
│   └── DOCUMENTATION.md
│
├── resources/
│   ├── icons/
│   └── images/
│
├── build/
│   └── LibraryManagementSystem.jar
│
└── README.md
```

## ⚙️ Installation Guide
### 1️⃣ Clone the Repository
```
    git clone https://github.com/swapanilgit/library-management-system.git
```
### 2️⃣ Open Project in IDE

Open the project using:

- ##### IntelliJ IDEA
- ##### Eclipse
- ##### NetBeans

### 3️⃣ Setup MySQL Database

Create database:
```bash
    CREATE DATABASE library_db;
```
Import SQL file:
```bash
    Import SQL file:
```
### 4️⃣ Configure Database Connection

Update database credentials inside:
```Java
    DatabaseConnection.java
```
```java
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";
```
### 5️⃣ Add MySQL JDBC Driver

Download MySQL Connector/J and add it to project libraries.

### 6️⃣ Run Application

Run:
```bash
    Main.java
```
or execute:
```bash
    LibraryManagementSystem.jar
```
## 🖥️ GUI Screens
### Dashboard
- Statistics cards
- Quick actions
- Alerts section

### Book Management
- Search books
-  Add/Edit/Delete books
- Inventory management

### Member Management
- Register members
- Update records
- Membership tracking
### Transactions
- Borrow books
- Return books
- Due date tracking

### Reports
- Analytics
- Export reports
- Popular books

---
## 📊 Database Tables

### Books Table

| Column    | Type    |
| --------- | ------- |
| id        | INT     |
| isbn      | VARCHAR |
| title     | VARCHAR |
| author    | VARCHAR |
| genre     | VARCHAR |
| year      | INT     |
| quantity  | INT     |
| available | INT     |

---
### Members Table

| Column  | Type    |
| ------- | ------- |
| id      | INT     |
| name    | VARCHAR |
| email   | VARCHAR |
| phone   | VARCHAR |
| address | TEXT    |
| status  | VARCHAR |

---
### Transactions Table

| Column      | Type    |
| ----------- | ------- |
| id          | INT     |
| member_id   | INT     |
| book_id     | INT     |
| borrow_date | DATE    |
| due_date    | DATE    |
| return_date | DATE    |
| status      | VARCHAR |

---

## 🔐 Authentication

### Default Admin Login:

```bash
  Username: admin
  Password: admin123
```
---

### 🧪 Testing

```bash
  JUnit Test Runner
```

### Covered modules:

- DAO operations
- Validation logic
- Search functionality
- Borrow/return system
---

## 📦 Packaging as Executable JAR

### Compile

``` bash
  javac Main.java
```
### Create JAR

```agsl
    jar cfe LibraryManagementSystem.jar Main *
```
---
## 🎯 Project Objectives
- Automate library operations
- Improve data management
- Reduce manual work
- Provide better search functionality
- Generate useful reports
---

## 📈 Future Enhancements
- Barcode scanner integration
-  Email notifications
-  Fine payment gateway
-  Cloud database support
-  Mobile application
-  Dark mode UI
-  QR code support
---
## 📸 Sample Output

🏛️ LIBRARY MANAGEMENT SYSTEM - DASHBOARD
=========================================
```
📊 LIBRARY STATISTICS:
Total Books: 1245
Available Books: 856
Total Members: 156
Overdue Books: 12

📚 RECENTLY ADDED BOOKS:
1. Clean Code
2. Effective Java
3. Introduction to Algorithms
```
---

## 👨‍💻 Author

 Swapanil Gupta

---


