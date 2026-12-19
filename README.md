# Employee Management System using Java JDBC

## 📌 Project Overview

The Employee Management System is a database management project developed using Java, JDBC and MySQL. It allows users to perform CRUD operations on employee records through a menu-driven interface.

## 🛠️ Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- Lombok
- Maven
- Eclipse IDE

## ✨ Project Features

1. **Insert Employee Records** – Add new employee details to the database.
2. **Update Employee Records** – Update individual employee fields using Employee ID.
3. **Delete Employee Records** – Delete employee records using Employee ID.
4. **Show Employee By ID** – Display a specific employee's details.
5. **Show All Employees** – Display all employee records from the database.

## 👤 Employee Details

**Person (Superclass)**
- Name
- Age
- Gender

**Employee (Subclass)**
- Employee ID
- Designation
- Salary
- Experience
- Company Name

## 🧩 OOP Concepts Used

- **Inheritance:** Employee class extends the Person superclass and inherits its properties.
- **Encapsulation:** Private data members with Getter and Setter methods.
- **Constructors:** Default and Parameterized Constructors.
- **ToString():** Used to represent object data as a String.

## 🔌 JDBC Concepts Used

- Database Connection using DriverManager.
- PreparedStatement for Insert, Update and Delete operations.
- Statement for retrieving all employee records.
- ResultSet for fetching employee information.
- Exception Handling.
- Database Resource Management.

## 🗄️ Database Configuration

- **Database Name:** `jdbc_practice`
- **Table Name:** `employee`
- **Database:** MySQL
- **Port:** 3306

## 👩‍💻 Author

**Diksha Ghogare**

## 📌 Project Type
Core Java Project
