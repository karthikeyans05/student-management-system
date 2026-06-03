package com.student.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.student.model.Student;
import com.student.util.DBConnection;

public class StudentDAOImpl implements StudentDAO {

	Connection con = null;
	PreparedStatement ps = null;

	// ADD STUDENT
	@Override
	public boolean addStudent(Student s) {

		boolean status = false;

		try {
			con = DBConnection.getConnection();

			String query = "insert into students (name, email, phone, course, age) values (?,?,?,?,?)";

			ps = con.prepareStatement(query);
			ps.setString(1, s.getName());
			ps.setString(2, s.getEmail());
			ps.setString(3, s.getPhone());
			ps.setString(4, s.getCourse());
			ps.setInt(5, s.getAge());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
				System.out.println("Student added successfully");
			}

		} catch (SQLException e) {
			System.out.println("Error adding student");
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return status;
	}

	// UPDATE STUDENT
	@Override
	public boolean updateStudent(Student s) {

		boolean status = false;

		try {
			con = DBConnection.getConnection();

			String query = "update students set name=?, email=?, phone=?, course=?, age=? where id=?";

			ps = con.prepareStatement(query);
			ps.setString(1, s.getName());
			ps.setString(2, s.getEmail());
			ps.setString(3, s.getPhone());
			ps.setString(4, s.getCourse());
			ps.setInt(5, s.getAge());
			ps.setInt(6, s.getId());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
				System.out.println("Student updated");
			}

		} catch (SQLException e) {
			System.out.println("Error updating student");
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return status;
	}

	// DELETE STUDENT
	@Override
	public boolean deleteStudent(int id) {

		boolean status = false;

		try {
			con = DBConnection.getConnection();

			String query = "delete from students where id=?";

			ps = con.prepareStatement(query);
			ps.setInt(1, id);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
				System.out.println("Student deleted");
			}

		} catch (SQLException e) {
			System.out.println("Error deleting student");
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return status;
	}

	// SEARCH STUDENT BY ID
	@Override
	public Student searchStudent(int id) {

		Student student = null;

		try {
			con = DBConnection.getConnection();

			String query = "select * from students where id=?";

			ps = con.prepareStatement(query);
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				student = new Student();
				student.setId(rs.getInt("id"));
				student.setName(rs.getString("name"));
				student.setEmail(rs.getString("email"));
				student.setPhone(rs.getString("phone"));
				student.setCourse(rs.getString("course"));
				student.setAge(rs.getInt("age"));
			} else {
				System.out.println("No student found with id: " + id);
			}

		} catch (SQLException e) {
			System.out.println("Error searching student");
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return student;
	}

	// GET ALL STUDENTS
	@Override
	public List<Student> getAllStudents() {

		List<Student> list = new ArrayList<Student>();

		try {
			con = DBConnection.getConnection();

			String query = "select * from students";

			ps = con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Student student = new Student();
				student.setId(rs.getInt("id"));
				student.setName(rs.getString("name"));
				student.setEmail(rs.getString("email"));
				student.setPhone(rs.getString("phone"));
				student.setCourse(rs.getString("course"));
				student.setAge(rs.getInt("age"));

				list.add(student);
			}

		} catch (SQLException e) {
			System.out.println("Error getting students");
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return list;
	}

}
