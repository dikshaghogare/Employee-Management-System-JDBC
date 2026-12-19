# 👨‍💼 Employee Management System | Java JDBC & MySQL

---

## 📌 Project Overview


The **Employee Management System** is a console-based Java application developed using Java, JDBC, and MySQL to manage employee records efficiently.

It provides a menu-driven interface to perform CRUD (Create, Read, Update, Delete) operations and demonstrates the practical implementation of Object-Oriented Programming concepts and JDBC database connectivity.

## 🛠️ Technologies Used


- Java
- JDBC (Java Database Connectivity)
- MySQL
- Lombok
- Java Properties File
- Eclipse IDE

## ✨ Application Features


### 1. ➕ Insert Employee

Add new employee records to the database with complete employee details.

### 2. ✏️ Update Employee

Update individual employee fields independently using Employee ID.

### 3. 🗑️ Delete Employee

Delete employee records using Employee ID.

### 4. 🔍 Show Employee by ID

Retrieve and display a specific employee record using Employee ID.

### 5. 📋 Show All Employees

Retrieve and display all employee records stored in the database.

## 🧠 Object-Oriented Programming Concepts


- **Inheritance:** Employee class extends Person class to reuse common properties.
- **Encapsulation:** Private fields with getters and setters.
- **Constructors:** Default and parameterized constructors.
- **Lombok:** Uses annotations to reduce boilerplate code.

## 🔗 JDBC Concepts Implemented


- JDBC Driver Loading using `Class.forName()`.
- Database Connection using `DriverManager`.
- SQL execution using `PreparedStatement`.
- Data retrieval using `ResultSet`.
- CRUD operations.
- Exception handling using `try-catch-finally`.
- Database resource management.

## ⚙️ Database Configuration


The application uses an external `db_info.properties` file to manage database connection details.

- Create a file named `db_info.properties` in the **project root directory** in Eclipse IDE.
- Store the database driver, URL, database name, username, and password in this file.
- The Java `Properties` class is used to read these configuration values.
- The configuration file is maintained separately from the Java source code.

## 🗄️ Database Setup


Create a MySQL database named `jdbc_practice`.

```sql
CREATE DATABASE jdbc_practice;
```

Select the database:

```sql
USE jdbc_practice;
```

Create the employee table:

```sql
CREATE TABLE employee (
    name VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    employee_id INT PRIMARY KEY,
    designation VARCHAR(100),
    salary DOUBLE,
    experience INT,
    company_name VARCHAR(150)
);
```

## 👩‍💻 Author


**Diksha Ghogare**

## 📌 Project Type

Core Java Project
