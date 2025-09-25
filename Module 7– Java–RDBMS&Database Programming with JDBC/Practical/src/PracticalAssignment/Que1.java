package PracticalAssignment;

//1.1 Write a simple Java program to connect to a MySQL database using JDBC. Demonstrate the 
//process of loading a JDBC driver and establishing a connection.

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class Que1 {
	public static void main(String[] args) {
		// Database URL, username and password
		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "1234";

		try {
			// 1. Load JDBC Driver 
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("JDBC Driver loaded successfully!");

			// 2. Establish Connection
			Connection conn = DriverManager.getConnection(url, user, password);
			System.out.println("Connection established successfully!");

			// 3. Close the connection
			conn.close();
			System.out.println("Connection closed.");
		} catch (ClassNotFoundException e) {
			System.out.println("MySQL JDBC Driver not found.");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("Connection failed!");
			e.printStackTrace();
		}
	}
}
