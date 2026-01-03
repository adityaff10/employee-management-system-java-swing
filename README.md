# Employee Management System (Java Desktop Application)

## Overview
A desktop-based Employee Management System developed using Java Swing and JDBC.
This project was built as an early hands-on application to understand Java OOP,
database connectivity, and CRUD operations.

## Tech Stack
- Java (Core Java, OOP)
- Java Swing (JFrame, JTable)
- JDBC
- MySQL
- Eclipse IDE

## Features
- Onboard new employees
- View all employees in a tabular format
- Search employee by ID
- Update employee details
- Delete employee records
- DAO pattern for database operations

## Design Highlights
- DAO pattern for clean separation of database logic
- POJO-based data modeling
- PreparedStatement for SQL injection safety
- Multi-frame navigation using Swing

## Application Screenshots

### Home Screen
<img src="screenshots/home-screen.png" width="650"/>

### Add Employee
<img src="screenshots/add-employee.png" width="650"/>

### View All Employees
<img src="screenshots/view-all-employees.png" width="650"/>

### Update Employee
<img src="screenshots/update-employee.png" width="650"/>

### Delete Employee
<img src="screenshots/delete-employee.png" width="650"/>

## Learning Outcome
- Strong understanding of JDBC and SQL
- Hands-on experience with desktop UI development
- Practical application of OOP concepts
- Error handling and user feedback

## Future Enhancements
- Convert backend to Spring Boot REST APIs
- Replace Swing UI with React frontend
- Add validation layer and pagination
- Introduce Hibernate / JPA