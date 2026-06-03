// Student Management System - JavaScript file
// Note: In real project this will connect to Java Servlet/Backend
// For now using array to store data (just for testing the UI)

var students = [
    { id: 1, name: "Rahul Sharma", email: "rahul@gmail.com", phone: "9876543210", course: "BCA", age: 19 },
    { id: 2, name: "Priya Nair", email: "priya@gmail.com", phone: "9123456789", course: "MCA", age: 21 },
    { id: 3, name: "Amit Kumar", email: "amit@gmail.com", phone: "9988776655", course: "BSc CS", age: 20 }
];

var nextId = 4; // auto increment id

// this function shows the form and hides others
function showForm(formId) {
    // hide all forms first
    document.getElementById("addForm").style.display = "none";
    document.getElementById("updateForm").style.display = "none";
    document.getElementById("deleteForm").style.display = "none";
    document.getElementById("searchForm").style.display = "none";
    document.getElementById("allStudents").style.display = "none";
    document.getElementById("msgDiv").innerHTML = "";

    // show the selected form
    document.getElementById(formId).style.display = "block";
}

// ADD STUDENT
function addStudent() {
    var name = document.getElementById("addName").value;
    var email = document.getElementById("addEmail").value;
    var phone = document.getElementById("addPhone").value;
    var course = document.getElementById("addCourse").value;
    var age = document.getElementById("addAge").value;

    // simple validation
    if (name == "" || email == "" || phone == "" || course == "" || age == "") {
        document.getElementById("msgDiv").innerHTML = "<p class='error-msg'>Please fill all fields!</p>";
        return;
    }

    var newStudent = {
        id: nextId,
        name: name,
        email: email,
        phone: phone,
        course: course,
        age: parseInt(age)
    };

    students.push(newStudent);
    nextId++;

    document.getElementById("msgDiv").innerHTML = "<p class='success-msg'>Student added successfully!</p>";

    // clear the form
    document.getElementById("addName").value = "";
    document.getElementById("addEmail").value = "";
    document.getElementById("addPhone").value = "";
    document.getElementById("addCourse").value = "";
    document.getElementById("addAge").value = "";
}

// UPDATE STUDENT
function updateStudent() {
    var id = parseInt(document.getElementById("updateId").value);
    var name = document.getElementById("updateName").value;
    var email = document.getElementById("updateEmail").value;
    var phone = document.getElementById("updatePhone").value;
    var course = document.getElementById("updateCourse").value;
    var age = document.getElementById("updateAge").value;

    if (id == "" || name == "" || email == "" || phone == "" || course == "" || age == "") {
        document.getElementById("msgDiv").innerHTML = "<p class='error-msg'>Please fill all fields!</p>";
        return;
    }

    var found = false;
    for (var i = 0; i < students.length; i++) {
        if (students[i].id == id) {
            students[i].name = name;
            students[i].email = email;
            students[i].phone = phone;
            students[i].course = course;
            students[i].age = parseInt(age);
            found = true;
            break;
        }
    }

    if (found) {
        document.getElementById("msgDiv").innerHTML = "<p class='success-msg'>Student updated successfully!</p>";
    } else {
        document.getElementById("msgDiv").innerHTML = "<p class='error-msg'>Student not found with ID: " + id + "</p>";
    }
}

// DELETE STUDENT
function deleteStudent() {
    var id = parseInt(document.getElementById("deleteId").value);

    if (document.getElementById("deleteId").value == "") {
        document.getElementById("msgDiv").innerHTML = "<p class='error-msg'>Please enter student ID!</p>";
        return;
    }

    var found = false;
    for (var i = 0; i < students.length; i++) {
        if (students[i].id == id) {
            students.splice(i, 1); // removes from array
            found = true;
            break;
        }
    }

    if (found) {
        document.getElementById("msgDiv").innerHTML = "<p class='success-msg'>Student deleted successfully!</p>";
        document.getElementById("deleteId").value = "";
    } else {
        document.getElementById("msgDiv").innerHTML = "<p class='error-msg'>Student not found with ID: " + id + "</p>";
    }
}

// SEARCH STUDENT
function searchStudent() {
    var id = parseInt(document.getElementById("searchId").value);

    if (document.getElementById("searchId").value == "") {
        document.getElementById("searchResult").innerHTML = "<p class='error-msg'>Please enter student ID!</p>";
        return;
    }

    var foundStudent = null;
    for (var i = 0; i < students.length; i++) {
        if (students[i].id == id) {
            foundStudent = students[i];
            break;
        }
    }

    if (foundStudent != null) {
        var html = "<div class='alert alert-info'>";
        html += "<b>Student Found!</b><br><br>";
        html += "<b>ID:</b> " + foundStudent.id + "<br>";
        html += "<b>Name:</b> " + foundStudent.name + "<br>";
        html += "<b>Email:</b> " + foundStudent.email + "<br>";
        html += "<b>Phone:</b> " + foundStudent.phone + "<br>";
        html += "<b>Course:</b> " + foundStudent.course + "<br>";
        html += "<b>Age:</b> " + foundStudent.age + "<br>";
        html += "</div>";

        document.getElementById("searchResult").innerHTML = html;
    } else {
        document.getElementById("searchResult").innerHTML = "<p class='error-msg'>No student found with ID: " + id + "</p>";
    }
}

// VIEW ALL STUDENTS
function showAllStudents() {
    // hide all forms
    document.getElementById("addForm").style.display = "none";
    document.getElementById("updateForm").style.display = "none";
    document.getElementById("deleteForm").style.display = "none";
    document.getElementById("searchForm").style.display = "none";
    document.getElementById("msgDiv").innerHTML = "";

    // show table
    document.getElementById("allStudents").style.display = "block";

    var tbody = document.getElementById("studentTableBody");
    tbody.innerHTML = ""; // clear old data

    if (students.length == 0) {
        tbody.innerHTML = "<tr><td colspan='6' class='text-center'>No students found</td></tr>";
        return;
    }

    for (var i = 0; i < students.length; i++) {
        var row = "<tr>";
        row += "<td>" + students[i].id + "</td>";
        row += "<td>" + students[i].name + "</td>";
        row += "<td>" + students[i].email + "</td>";
        row += "<td>" + students[i].phone + "</td>";
        row += "<td>" + students[i].course + "</td>";
        row += "<td>" + students[i].age + "</td>";
        row += "</tr>";
        tbody.innerHTML += row;
    }
}
