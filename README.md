# 🎓 College Student Management System (Java)

## 📌 Project Overview

This project is a **Java Console-Based College Student Management System** developed using Object-Oriented Programming concepts and the Java Collections Framework.

The system allows users to search and display student details by entering:

* Department
* Year
* Division
* Roll Number

Student data is stored using **nested HashMaps**, demonstrating structured data handling and real-world program design in Java.

---

## 🚀 Features

* 🔎 Search student details using Department, Year, Division, and Roll Number
* 🧱 Implementation of core **OOP Concepts**

  * Interface
  * Encapsulation
  * Classes & Objects
* 📊 Uses **Java Collections Framework**

  * HashMap
  * Nested Map Structure
* ⚠️ Basic Exception Handling
* 🖥️ Clean Console-Based Interface

---

## 🛠️ Technologies Used

* Java
* OOP (Object-Oriented Programming)
* Java Collections (HashMap)
* Scanner Class
* Exception Handling

---

## 📂 Project Structure

```
📦 College Student Management System
 ┣ 📄 Main.java          → Entry point of the application
 ┣ 📄 Student.java       → Student class with attributes and methods
 ┣ 📄 Students.java      → Interface defining student behaviour
 ┗ 📄 CollegeData.java   → Stores and manages student data using nested Maps
```

---

## ⚙️ How It Works

1. The program loads student data from `CollegeData.java`.
2. User enters:

   * Department
   * Year
   * Division
   * Roll Number
3. The system searches using nested HashMaps:

```
Department → Year → Division → RollNo → Student Object
```

4. If a student exists → Details are displayed.
   Otherwise → "Student not found" message appears.

---

## ▶️ How to Run

### Step 1 — Compile

```
javac Main.java
```

### Step 2 — Run

```
java Main
```

---

## 🧠 Concepts Demonstrated

* Object-Oriented Programming
* Interface Implementation
* Encapsulation
* Nested Data Structures
* Exception Handling
* Java Console Application Design

---

## 📷 Sample Output

```
========== R H Sapat COE ==========
Enter Department : AIDS
Enter Year : 2
Enter Division : A
Enter Roll Number : 10

---------- Student Details ----------
College : R H Sapat COE
Department : AIDS
Division : A
Year : 2
Roll No : 10
Name : Omkar
Mobile No : **********
Gmail : **********
```

---

## 👨‍💻 Author

**Om Kapse**
Final Year Computer Engineering Student
