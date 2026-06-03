package com.student;

import java.util.List;
import java.util.Scanner;

import com.student.dao.StudentDAO;
import com.student.dao.StudentDAOImpl;
import com.student.model.Student;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		StudentDAO dao = new StudentDAOImpl();

		int choice;

		System.out.println("==============================");
		System.out.println("  Student Management System");
		System.out.println("==============================");

		do {
			System.out.println("\n--- MENU ---");
			System.out.println("1. Add Student");
			System.out.println("2. Update Student");
			System.out.println("3. Delete Student");
			System.out.println("4. Search Student");
			System.out.println("5. View All Students");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();

			switch (choice) {

			case 1:
				// add student
				System.out.println("\n--- Add Student ---");
				Student s1 = new Student();

				sc.nextLine(); // consuming newline
				System.out.print("Enter Name: ");
				s1.setName(sc.nextLine());

				System.out.print("Enter Email: ");
				s1.setEmail(sc.nextLine());

				System.out.print("Enter Phone: ");
				s1.setPhone(sc.nextLine());

				System.out.print("Enter Course: ");
				s1.setCourse(sc.nextLine());

				System.out.print("Enter Age: ");
				s1.setAge(sc.nextInt());

				boolean added = dao.addStudent(s1);
				if (added) {
					System.out.println("Student added succesfully!");
				} else {
					System.out.println("Failed to add student.");
				}
				break;

			case 2:
				// update student
				System.out.println("\n--- Update Student ---");
				Student s2 = new Student();

				System.out.print("Enter Student ID to update: ");
				s2.setId(sc.nextInt());
				sc.nextLine();

				System.out.print("Enter New Name: ");
				s2.setName(sc.nextLine());

				System.out.print("Enter New Email: ");
				s2.setEmail(sc.nextLine());

				System.out.print("Enter New Phone: ");
				s2.setPhone(sc.nextLine());

				System.out.print("Enter New Course: ");
				s2.setCourse(sc.nextLine());

				System.out.print("Enter New Age: ");
				s2.setAge(sc.nextInt());

				boolean updated = dao.updateStudent(s2);
				if (updated) {
					System.out.println("Student updated succesfully!");
				} else {
					System.out.println("Update failed. Check ID.");
				}
				break;

			case 3:
				// delete student
				System.out.println("\n--- Delete Student ---");
				System.out.print("Enter Student ID to delete: ");
				int delId = sc.nextInt();

				boolean deleted = dao.deleteStudent(delId);
				if (deleted) {
					System.out.println("Student deleted succesfully!");
				} else {
					System.out.println("Delete failed. Check ID.");
				}
				break;

			case 4:
				// search student
				System.out.println("\n--- Search Student ---");
				System.out.print("Enter Student ID to search: ");
				int searchId = sc.nextInt();

				Student found = dao.searchStudent(searchId);
				if (found != null) {
					System.out.println("\nStudent Details:");
					System.out.println("ID     : " + found.getId());
					System.out.println("Name   : " + found.getName());
					System.out.println("Email  : " + found.getEmail());
					System.out.println("Phone  : " + found.getPhone());
					System.out.println("Course : " + found.getCourse());
					System.out.println("Age    : " + found.getAge());
				} else {
					System.out.println("Student not found!");
				}
				break;

			case 5:
				// view all students
				System.out.println("\n--- All Students ---");
				List<Student> students = dao.getAllStudents();

				if (students.isEmpty()) {
					System.out.println("No students in database.");
				} else {
					System.out.printf("%-5s %-20s %-25s %-15s %-15s %-5s%n", "ID", "Name", "Email", "Phone", "Course",
							"Age");
					System.out.println(
							"-------------------------------------------------------------------------------------");
					for (Student st : students) {
						System.out.printf("%-5d %-20s %-25s %-15s %-15s %-5d%n", st.getId(), st.getName(),
								st.getEmail(), st.getPhone(), st.getCourse(), st.getAge());
					}
				}
				break;

			case 6:
				System.out.println("Thank you! Bye.");
				break;

			default:
				System.out.println("Wrong choice! Please enter 1-6");
			}

		} while (choice != 6);

		sc.close();
	}

}
