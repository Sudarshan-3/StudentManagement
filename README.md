# Student Management System

A simple, efficient Java Console Application to manage student records. This system allows you to add, view, search, update, delete, and analyze student marks using a MySQL database.

---

## 📋 Features

*   **Add Student**: Register a new student with ID, Name, and Marks.
*   **View All Students**: Display a list of all registered students.
*   **Search Student**: Find students by their unique ID or by Name.
*   **Update Marks**: Modify the marks of an existing student.
*   **Delete Student**: Remove a student record from the database.
*   **Analyze Marks**: View statistics like Highest Marks, Lowest Marks, and the Top 3 Students.

---

## ⚙️ Prerequisites

Before running this project, ensure you have the following installed:

1.  **Java Development Kit (JDK)** (version 8 or higher)
2.  **MySQL Database Server**
3.  **MySQL JDBC Driver** (included in library path or classpath)

---

## 🛠️ Step-by-Step Setup Guide

### 1. Database Setup
First, we need to create the database and table.
1.  Open your MySQL Command Line Client or MySQL Workbench.
2.  Run the script located in `Studentdb/Studentdb.sql`, or manually run these SQL commands:

```sql
create database studentdb;
use studentdb;

create table student(
    id int primary key,
    name varchar(100),
    marks int
);
```

### 2. Configure Database Connection ⚠️ **(IMPORTANT)**
This application connects to your local database. You **MUST** update the username and password to match your MySQL installation.

1.  Navigate to `src/studentapp/dao/StudentDAO.java`.
2.  Find the following lines (around line 9-11):

```java
private final String URL = "jdbc:mysql://localhost:3306/studentdb";
private final String USER = "root";  // <-- Change if your username is different
private final String PASSWORD = "YOUR_PASSWORD"; // <-- REPLACE WITH YOUR MYSQL PASSWORD
```
3.  **Save the file.**

### 3. Compile and Run
Open your terminal or command prompt in the **root directory** of the project (where this README is located).

**To Compile:**
```bash
javac -d bin src/studentapp/model/*.java src/studentapp/dao/*.java src/studentapp/service/*.java src/studentapp/main/*.java
```

**To Run:**
```bash
java -cp "bin;lib/mysql-connector-java-8.0.26.jar" studentapp.main.StudentApp
```
*(Note: Ensure you have the MySQL connector jar in a `lib` folder or added to your classpath immediately. If you are using an IDE like Eclipse or IntelliJ, just add the JDBC jar to your project libraries and run `StudentApp.java`)*

---

## 🖥️ Application Preview

### Main Menu
When you run the application, you will see this interactive menu:

```text
--- Student Management ---
1. Add Student
2. View all Students
3. Search Student
4. Update Marks
5. Delete Student
6. Analyze Marks
7. Exit
Choose a number : _
```

### Example: Adding a Student
```text
Choose a number : 1
Enter Id: 101
Enter Name: Sudarshan
Enter Marks: 95
Student added
```

### Example: Viewing Students (Table Format)
```text
Choose a number : 2

Student [id=101, name=Sudarshan, marks=95]
Student [id=102, name=Rahul, marks=88]

```

### Example: Analyzing Marks
```text
Choose a number : 6
---- MARKS SUMMARY ----

Average Marks: 77.00

Maximum marks: 88.0

Highest Marks:
Id: 3, Name: Pavan, Marks: 88

Lowest Marks:
Id: 2, Name: Siva, Marks: 65

Top 3 Students:
Id: 3, Name: Pavan, Marks: 88
Id: 1, Name: Sudarshan, Marks: 78
Id: 2, Name: Siva, Marks: 65
-------------------------
```

---

## 📂 Project Structure

*   **src/studentapp/main**: Contains the `StudentApp` class (Entry point).
*   **src/studentapp/model**: Contains the `Student` class (Data structure).
*   **src/studentapp/dao**: Contains `StudentDAO` (Database operations).
*   **src/studentapp/service**: Contains `StudentService` (Business logic).
*   **Studentdb**: Contains the SQL script for database creation.
