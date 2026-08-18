# test_code
Java Expense Tracker

A simple console-based Expense Tracker application developed in Java. The project allows users to add, view, update, delete, and analyze their expenses through a menu-driven interface.

Features
Add a new expense
View all saved expenses
Update an existing expense
Delete an expense
Calculate total expenses
Filter expenses by category
Generate a monthly expense report
Save expense data using Java file serialization
Load previously saved expenses when the application starts

Technologies Used
Java
Java Collections (ArrayList)
Java Serialization (ObjectOutputStream and ObjectInputStream)
File Handling
Scanner for console input

Project Structure
Java-Expense-Tracker/
│
├── Expense.java
├── ExpenseManager.java
├── Main.java
├── README.md
└── .gitignore

File Description
Main.java
Contains the main method.
Provides the menu-driven console interface.
Accepts user input and calls the required operations.

Expense.java
Represents an individual expense.
Stores:
Expense ID
Date
Amount
Category
Description

ExpenseManager.java
Manages the expense records.
Provides operations for adding, viewing, updating, deleting, filtering, and reporting expenses.
Handles saving and loading expense data.

How to Run
Prerequisites
Make sure Java JDK is installed on your computer.

Check the Java installation:
java -version
javac -version

Compile the Project
Open a terminal in the folder containing the three .java files and run:
javac *.java

Run the Application
java Main

Application Menu
========== EXPENSE TRACKER ==========
1. Add Expense
2. View Expenses
3. Update Expense
4. Delete Expense
5. Show Total Expense
6. Filter By Category
7. Monthly Report
8. Exit

Data Storage
The application uses Java serialization to save expense records in a file named:

expenses.dat

This file is automatically created when an expense is saved. It is a local runtime data file and is excluded from Git using .gitignore.

Date Format

When adding an expense, enter the date in:
dd-mm-yyyy

For the monthly report, enter:
mm-yyyy

For example:
08-2026

Example Expense
ID: 1 | Date: 18-08-2026 | Amount: ₹250.0 | Category: Food | Description: Lunch

Java Concepts Demonstrated
This project demonstrates practical use of:
Classes and Objects
Encapsulation
Constructors
Getters and Setters
ArrayList
Iterator
Exception Handling
File Handling
Object Serialization
Deserialization
Loops and Conditional Statements
Switch-Case
Scanner for User Input
