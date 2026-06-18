# 🎓 Java University Management System

A console-based **University Management System** developed in **Java** to demonstrate the core principles of **Object-Oriented Programming (OOP)**. The application manages different university members such as Students, Professors, Administrators, and Heads of Department using inheritance, interfaces, packages, collections, and modern Java features.

---

## 📖 Overview

This project is designed to showcase the implementation of fundamental Java concepts in a real-world scenario. It follows an object-oriented design where different university roles inherit common properties from a base `Person` class while implementing role-specific behaviors through interfaces.

---

## ✨ Features

* Add multiple Students dynamically
* Add multiple Professors dynamically
* Add Administrator details
* Add Head of Department details
* Display person information
* Evaluate student and professor performance
* Track attendance
* Calculate salary
* Conduct research (Professor)
* Conduct meetings (Administrator & Head of Department)
* Interactive console-based menu
* Rule Switch (`case ->`) implementation

---

## 🛠 Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Java Collections
* Scanner Class
* Packages
* Interfaces
* Inheritance
* Polymorphism

---

## 📂 Project Structure

```text
UniversityManagementSystem/
│
├── Interfaces/
│   ├── AttendanceTrackable.java
│   ├── Evaluatable.java
│   ├── Leadership.java
│   ├── Payable.java
│   └── Researchable.java
│
├── Models/
│   ├── Person.java
│   ├── Student.java
│   ├── Professor.java
│   ├── Administrator.java
│   └── HeadOfDepartment.java
│
├── MainClass.java
└── README.md
```

---

## 🏗 Object-Oriented Concepts Demonstrated

### Classes & Objects

Models real-world university entities such as Student, Professor, Administrator, and Head of Department.

### Inheritance

```
Person
│
├── Student
├── Professor
├── Administrator
└── HeadOfDepartment
```

### Interfaces

The project demonstrates multiple interface implementation.

* AttendanceTrackable
* Evaluatable
* Payable
* Researchable
* Leadership

### Polymorphism

Different classes implement common interfaces while providing their own behavior.

### Encapsulation

Class attributes are encapsulated with constructors and methods.

### Packages

The project is organized into multiple packages for better maintainability.

---

## 🚀 Getting Started

### Clone Repository

```bash
git clone https://github.com/asqar268008/java_university_management_system.git
```

### Navigate to Project

```bash
cd java-university-management-system
```

### Compile

```bash
javac MainClass.java Models/*.java Interfaces/*.java
```

### Run

```bash
java MainClass
```

---

## 📌 Sample Menu

```text
University Management System
----------------------------
1. Add Student
2. Add Professor
3. Head of Department
4. Add Administrator
5. Exit
```

---

## 💻 Sample Output

```text
Enter Student Name: Alice
Enter Student ID: 101

Student Name: Alice, ID: 101

Alice's performance evaluated
Alice's attendance marked
```

---

## 📚 Java Concepts Covered

* Classes & Objects
* Constructors
* Method Overriding
* Abstract Design Principles
* Interfaces
* Packages
* Collections
* Arrays
* Scanner
* Loops
* Rule Switch Expressions
* Exception-safe Input Handling (future enhancement)

---

## 🔮 Future Enhancements

* Store data using ArrayList
* Search records by ID
* Update and delete records
* File handling for persistent storage
* Exception handling
* Database integration (MySQL)
* JDBC Connectivity
* GUI using JavaFX or Swing
* REST API using Spring Boot

---

## 🎯 Learning Outcomes

This project demonstrates practical implementation of Java OOP concepts by building a modular and extensible console application. It serves as a beginner-friendly project for understanding software design, object-oriented programming, and Java application development.

---

## 👨‍💻 Author

**ASQAR ALI SMS**

* AI & ML Engineer
* Passionate about Java, Artificial Intelligence, Machine Learning, and Software Development.

---

## 📄 License

This project is licensed under the MIT License.
