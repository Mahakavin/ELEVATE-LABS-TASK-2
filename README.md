Student Record Management System (SRMS)
What, How, Where, When, Why Summary: A Java program implements a CLI-based CRUD system for managing student records by using a menu loop and an ArrayList<Object> to store data, fulfilling the task requirement to practice real-world data structure use and OOP concepts.
Project Description
This project is the implementation of Task 2: Student Record Management System for the JAVA DEVELOPER INTERNSHIP with Elevate Labs. The objective was to create a functional, CLI-based CRUD (Create, Read, Update, Delete) application to manage student records.

The system is built using core Java concepts, demonstrating proficiency in classes, collections, and basic object-oriented programming principles like encapsulation.
 Key Features (CRUD Operations)
The application provides a simple, menu-driven interface to perform the following operations on student records:

Create (Add): Allows the user to input a new student's ID, Name, and Marks, which are stored as a Student object.

Read (View): Allows the user to view either all student records or a selective student's details by searching for their ID.

Update: Allows the user to find a student by ID and modify their existing details (ID, Name, Marks).

Delete: Allows the user to find a student by ID and remove their record from the system.
 Implementation Details
Component	Description
Tools	Java (JDK), VS Code/IntelliJ CE
Data Structure	ArrayList<Object> is used to store multiple Student objects.
Student Class	Contains fields (id, name, marks) and utilizes getters and setters to enforce encapsulation.
SRMN Class	Contains the main method, the primary menu loop, and the logic for handling user input and executing all CRUD operations. How to Run the Program
Compile: Ensure both SRMN.java and Student.java files are in your project directory. Compile them using your IDE or the command line:

Bash
javac SRMN.java Student.java
Run: Execute the main class:

Bash
java SRMN
Interact: Follow the on-screen prompts to navigate the menu options (1 to add, 2 to View, 3 to Update, 4 to Delete).
