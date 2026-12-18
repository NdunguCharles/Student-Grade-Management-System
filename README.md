# Student-Grade-Management-System
A Java based Student Grade Management System using  Swing GUI and CSV file storage

## 1. Project Overview
The Student Grade Management System is a Java application developed to manage student information and academic grades. It provides both a console-based interface and a graphical user interface.

## 2. Features
- Add new students
- Search for students using their IDs
- Add student grades
- Calculate average grades
- Calculate letter grades
- Update student information
- Delete student records
- Display student records
- Save and load student records using CSV file storage
- Graphical user interface using Java Swing

## 3. Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Java Swing
- CSV file handling
- IntelliJ IDEA

## 4. Object-Oriented Programming Concepts
The project demonstrates:
- **Encapsulation:** Student information and grades are managed through class methods.
- **Inheritance:** Student and Teacher inherit from the abstract Person class.
- **Abstraction:** Person defines common behaviour through an abstract class and method.
- **Polymorphism:** Different Person subclasses provide their own implementation of getRole().

## 5. Project Structure
- `Person.java` – Abstract parent class.
- `Student.java` – Stores student information and grades.
- `Teacher.java` – Represents a teacher.
- `GradeManager.java` – Manages student records and CSV storage.
- `Main.java` – Console application entry point.
- `StudentGUI.java` – Graphical application entry point.

## 6. How to Run
1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Ensure all Java files are in the same source folder.
4. Run `StudentGUI.java` to launch the graphical interface.
5. Alternatively, run `Main.java` to launch the console version.

## 7. Data Storage
The application uses a CSV file named `students.csv` to store student records and grades. Records are loaded when the application starts and saved when changes are made.

## 8. Author
Student Grade Management System – University Project.
