package com.student.dao;

import java.util.List;
import com.student.model.Student;

public interface StudentDAO {

	// all methods for student operations

	public boolean addStudent(Student s);

	public boolean updateStudent(Student s);

	public boolean deleteStudent(int id);

	public Student searchStudent(int id);

	public List<Student> getAllStudents();

}
