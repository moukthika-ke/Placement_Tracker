# 🎓 College Placement Eligibility Tracker

A Java-based application designed to manage student academic records and evaluate their placement eligibility based on CGPA. The system provides student record management, searching, sorting, statistical calculations, file handling, and exception logging through a simple menu-driven interface.

## 📌 Project Overview

The **College Placement Eligibility Tracker** helps manage student information and identify students who meet the placement eligibility criteria.

The application uses Object-Oriented Programming concepts and Data Structures to perform various operations efficiently. Student records are stored in a text file so that data can be retained between program executions.

## ✨ Features

- **Add Student Records:** Enter student details, including roll number, name, CGPA, and aptitude score.
- **Display Student Records:** View all registered student details.
- **Linear Search:** Search for a student using their roll number.
- **Binary Search:** Find student records efficiently after sorting by roll number.
- **Sorting:** Arrange student records in ascending order of roll number.
- **Placement Eligibility:** Identify eligible students based on the CGPA requirement of 7.5 or above.
- **Average CGPA:** Calculate the average CGPA of all registered students.
- **Highest CGPA:** Find the student with the highest CGPA.
- **File Handling:** Store and retrieve student records using `students.txt`.
- **Exception Handling:** Handle invalid inputs and unexpected errors.
- **Error Logging:** Record application errors and stack traces in `error.log`.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **IDE:** Eclipse
- **Concepts:** Object-Oriented Programming (OOP)
- **Data Structures:** ArrayList
- **Searching Algorithms:** Linear Search and Binary Search
- **Sorting:** Sorting by Roll Number
- **File Handling:** FileReader, BufferedReader, FileWriter, PrintWriter
- **Exception Handling:** Try-Catch and custom input validation
- **Recursion:** Recursive methods for counting eligible students, calculating CGPA sum, and finding the highest CGPA.

## 📂 Project Structure

```text
CollegePlacementTracker/
│
├── Main.java
├── Student.java
├── Placement.java
├── ErrorLogger.java
│
├── students.txt
├── error.log
│
└── README.md
```

### Description of Java Files

| File | Description |
|---|---|
| `Main.java` | Main class containing the menu-driven application and user interaction. |
| `Student.java` | Stores student details, validates data, and checks placement eligibility. |
| `Placement.java` | Handles student records, searching, sorting, recursion, and calculations. |
| `ErrorLogger.java` | Creates and maintains the application error log. |
| `students.txt` | Stores student records for future use. |
| `error.log` | Stores application errors and stack traces. |

## 📊 Placement Eligibility Criteria

A student is considered eligible for placement if their CGPA is **7.5 or above**.

| CGPA | Eligibility |
|---|---|
| 9.0 | Eligible |
| 8.0 | Eligible |
| 7.5 | Eligible |
| 7.0 | Not Eligible |
| 6.5 | Not Eligible |

**Eligibility Condition:**

`CGPA >= 7.5`

## ▶️ How to Run the Project

### Prerequisites

- Java Development Kit (JDK) installed.
- Eclipse IDE or another Java-compatible IDE.

### Steps to Execute

1. Download or clone this repository.
2. Extract the downloaded ZIP file, if applicable.
3. Open Eclipse IDE.
4. Import the project or create a Java project.
5. Place the four `.java` files in the source folder.
6. Ensure `students.txt` is available in the program's working directory.
7. Open `Main.java`.
8. Run the program as a Java Application.

## 🖥️ Application Menu

The application provides the following menu options:

```text
===== PLACEMENT ELIGIBILITY TRACKER =====

1. Add a student
2. Display all students
3. Linear search by roll number
4. Binary search by roll number
5. Sort by roll number
6. Count eligible students (CGPA >= 7.5)
7. Average CGPA
8. Student with highest CGPA
0. Exit

Enter your choice:
```

## 💾 Sample Student Data

Student records are stored in `students.txt` in the following format:

```text
RollNumber,Name,CGPA,AptitudeScore
```

Example:

```text
105,Aarav,8.1,78
101,Diya,7.4,83
104,Ishaan,9.2,91
102,Meera,7.8,75
103,Kabir,6.9,88
```

The application loads existing student records when started and saves updated records when the program exits.

## 🧠 Concepts Demonstrated

This project demonstrates the practical implementation of:

- Classes and Objects
- Encapsulation
- Constructors
- Getters and Setters
- ArrayList
- Linear Search
- Binary Search
- Sorting Algorithms
- Recursion
- File Handling
- Exception Handling
- Data Validation

## 🚀 Future Enhancements

- Graphical User Interface (GUI).
- Database integration using MySQL.
- Student login and authentication.
- Advanced placement eligibility criteria.
- Placement statistics and visual reports.
- Export student reports to PDF.

## 👥 Project Information

**Project Name:** College Placement Eligibility Tracker

**Domain:** Java Application Development

**Programming Language:** Java

**Project Type:** Academic / Mini Project

---

⭐ If you find this project useful, feel free to explore the source code and learn from its implementation.

**Developed as an academic project to demonstrate Java programming, Object-Oriented Programming, Data Structures, and File Handling concepts.**
