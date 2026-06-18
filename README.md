# Student Record Management System

## Project Overview

This project is a Student Record Management System developed using Java Object-Oriented Programming (OOP) concepts and Java File I/O.

The system allows users to manage student records through a console-based interface. Student information includes Student ID, Name, Department, and GPA.

## Features

* Add Student
* Search Student by ID
* Update Student Information
* Delete Student
* Display All Students
* Generate Reports
* File Metadata Inspection
* Backup Creation

## System Architecture

### Student.java

Represents a student entity.

Attributes:

* Student ID
* Name
* Department
* GPA

Responsibilities:

* Data encapsulation
* GPA validation
* CSV conversion
* Object serialization support

### StorageManager.java

Handles all data management and file operations.

Responsibilities:

* CRUD operations
* File creation and management
* Text file storage
* Binary file storage
* Object serialization
* Report generation
* Backup creation
* File metadata inspection

### Main.java

Provides the user interface.

Responsibilities:

* Display menu
* Receive user input
* Call StorageManager methods
* Display results

## File Storage Methods

### Text Files

Uses:

* PrintWriter
* Scanner

Stores student data as comma-separated values.

Example:

101,Ahmed,IT,3.8

### Binary Files

Uses:

* DataOutputStream
* DataInputStream

Stores raw primitive data types for efficient storage.

### Object Serialization

Uses:

* ObjectOutputStream
* ObjectInputStream

Stores and restores complete ArrayList<Student> objects.

## Report Generation

The system generates:

* Total Students
* Highest GPA
* Lowest GPA
* Average GPA

## File Class Usage

The File class is used to:

* Create directories automatically
* Create files automatically
* Display file information:

  * File name
  * File path
  * File size
  * Last modified date

## Backup System

Uses:

* BufferedInputStream
* BufferedOutputStream

Creates a backup copy of serialized student records.

## Exception Handling

The system handles:

* IOException
* ClassNotFoundException
* NumberFormatException
* IllegalArgumentException

## Technologies Used

* Java
* OOP
* File I/O
* Streams
* Serialization
* Collections (ArrayList)
## Author

Ahmed Khaled