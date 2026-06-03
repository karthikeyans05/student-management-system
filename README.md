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

## How to Setup and Run

### Step 1 - Setup Database
1. Open MySQL Workbench or MySQL command line
2. Run the file: `database.sql`
3. This will create the database and table

### Step 2 - Setup Java Backend
1. Open Eclipse IDE
2. Create a new Java Project
3. Copy the src folder into your project
4. Add MySQL connector JAR to your project
   - Right click project -> Properties -> Java Build Path -> Add External JARs
   - Add `mysql-connector-java-8.x.x.jar`
5. Open `DBConnection.java` and change the password to your MySQL password
6. Run `Main.java` to test from console

### Step 3 - Open Frontend
1. Open the `webapp` folder
2. Open `index.html` in browser
3. The frontend works with sample data for now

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

---

## Note
- Make sure MySQL is running before running the Java code
- Default MySQL username is `root`, change password in DBConnection.java
- MySQL Connector JAR is needed separately (download from mysql.com)
