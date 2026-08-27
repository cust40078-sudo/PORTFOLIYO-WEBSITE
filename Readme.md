# Employee Management System

## Overview
This project is an Employee Management System built using Object-Oriented Programming (OOP) concepts in Java. It models an organizational hierarchy with an abstract parent `Employee` class and specialized subclasses (`Manager`, `Developer`, and `HR`).

## Features
- **Inheritance & Polymorphism:** Utilizes abstract parent classes and method overrides for specific salary calculations across roles.
- **Exception Handling:** Prevents adding employees with invalid or non-positive base salaries.
- **Dynamic Collection Management:** Manages employees using `ArrayList` and provides dynamic sorting based on calculated compensation.

## Project Structure
- `Employee.java`: Abstract parent class containing core employee attributes.
- `Manager.java`: Child class adding manager bonuses.
- `Developer.java`: Child class with experience-based bonus calculations.
- `HR.java`: Child class applying standard HR bonus rates.
- `EmployeeApp.java`: Main driver class handling list operations, sorting, and user interaction.