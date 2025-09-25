package PracticalAssignment;

//Write a program that executes a SELECTquery and processes the ResultSet to
//display records from the database..

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Que9 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "1234";

		try {
			// Step 1: Load JDBC Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("JDBC Driver loaded successfully.");

			// Step 2: Establish Connection
			Connection conn = DriverManager.getConnection(url, user, password);
			System.out.println("✅ Connected to database.");

			// Step 3: Create Statement
			Statement stmt = conn.createStatement();

			// Step 4: Execute SELECT query
			String sql = "SELECT * FROM students";
			ResultSet rs = stmt.executeQuery(sql);

			// Step 5: Process ResultSet
			System.out.println("✔ Records from students table:");
			while (rs.next()) {
				int id = rs.getInt("id"); // Access by column name
				String name = rs.getString("name");
				int age = rs.getInt("age");
				System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
			}

			// Step 6: Close Connection
			conn.close();
			System.out.println("Connection closed.");
		} catch (ClassNotFoundException e) {
			System.out.println("JDBC Driver not found!");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("Database error!");
			e.printStackTrace();
		}
	}
}
