# Student Management System

A simple project made using Core Java, JDBC, MySQL, HTML, CSS and Bootstrap.

---

## Features
- Add Student
- Update Student Details  
- Delete Student
- Search Student by ID
- View All Students

---

## Technologies Used
- Frontend: HTML, CSS, Bootstrap 5
- Backend: Core Java, JDBC
- Database: MySQL

---

## Project Structure

```
StudentManagementSystem/
│
├── src/
│   └── com/student/
│       ├── Main.java                  (main class - console app)
│       ├── model/
│       │   └── Student.java           (Student class)
│       ├── dao/
│       │   ├── StudentDAO.java        (interface)
│       │   └── StudentDAOImpl.java    (all CRUD operations)
│       └── util/
│           └── DBConnection.java      (database connection)
│
├── webapp/
│   ├── index.html                     (frontend page)
│   ├── css/
│   │   └── style.css
│   └── js/
│       └── app.js
│
└── database.sql                       (run this in MySQL first)
```

