# Student Management System (Console-Based – Plain Java)

## 📌 Project Overview
The **Student Management System** is a **menu-driven console application** developed using **Plain Java**.  
It is designed to manage student records efficiently while helping interns gain hands-on experience with **Core Java**, **OOP concepts**, **Collections**, **exception handling**, and **basic validation**.

This project does **not use any frameworks or databases**, ensuring a strong foundation in Java fundamentals.

---

## 🎯 Objective
- Practice Object-Oriented Programming (OOP) concepts
- Understand ArrayList operations
- Implement CRUD functionality
- Build a real-world console-based Java application
- Learn input validation and exception handling

---

## 🚀 Features

### Core Features
- Add new student records
- View all students
- Search student by ID
- Update student details
- Delete student records
- Menu-driven console interface

### Technical Features
- Uses **Plain Java only**
- Uses **ArrayList** for data storage
- Implements **OOP principles**
- Uses **Scanner** for input
- Proper **exception handling**
- Clean and readable code structure

---

## 🧱 Functional Requirements

### Student Class
Attributes:
- `int id`
- `String name`
- `int age`
- `String course`
- `double marks`

Includes:
- Constructors
- Getters and setters
- `toString()` method

---

### StudentService Class
Responsible for all student-related operations using `ArrayList<Student>`:
- `addStudent()`
- `viewAllStudents()`
- `searchStudentById(int id)`
- `updateStudent(int id)`
- `deleteStudent(int id)`

---

### Main Class (Menu Driven)
Displays the following menu:
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Exit



---

## ▶️ How to Run the Project

1. Download or clone the project
2. Open it in any Java IDE (VS Code / IntelliJ / Eclipse)
3. Compile and run the `Main.java` file
4. Follow the menu options in the console

### Requirements
- Java JDK 8 or higher
- Basic understanding of Java

---

## 📂 Folder Structure

StudentManagementSystem/
│
├── model/
│ └── Student.java
│
├── service/
│ └── StudentService.java
│
└── main/
└── Main.java


---

## ⚠️ Rules and Constraints

- No database is used
- No Spring Boot, Hibernate, or Lombok
- Plain Java only
- Proper exception handling is mandatory
- Code should be clean and readable
- Follow OOP principles strictly

---

## ⭐ Bonus Features (Optional)

- Validate marks (0–100 range)
- Prevent duplicate student IDs
- Sort students by marks or name
- Use file handling to save and load data

---

## ⚠️ Assumptions & Limitations

### Assumptions
- Each student has a unique ID
- Marks are between 0 and 100
- User enters valid input format

### Limitations
- Console-based application only
- Single-user system
- Data is lost on program exit (unless file handling is added)
- No GUI or database integration

---

## 🧠 Learning Outcomes
- Strong understanding of Core Java
- Hands-on experience with ArrayList
- Improved knowledge of OOP concepts
- Menu-driven program design
- Exception handling and validation
