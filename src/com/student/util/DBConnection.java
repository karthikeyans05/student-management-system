package com.student.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	// database details
	static String url = "jdbc:mysql://localhost:3306/studentdb";
	static String username = "root";
	static String password = "root"; // change this to your mysql password

	static Connection con = null;

	public static Connection getConnection() {

		try {
			// load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection(url, username, password);

			System.out.println("Connection successfull!!");

		} catch (ClassNotFoundException e) {
			System.out.println("Driver not found");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("Connection failed");
			e.printStackTrace();
		}

		return con;
	}

	// to close connection
	public static void closeConnection() {
		try {
			if (con != null) {
				con.close();
				System.out.println("Connection closed");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
