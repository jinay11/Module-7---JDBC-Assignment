package PracticalAssignment;

//8. Write a Java program that performs the following CRUD operations:
//Insert a new record.
//Update an existing record.
//Select and display records.
//Delete a record from the database.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Que8 {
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

			// -------------------------
			// INSERT operation
			// -------------------------
			String insertSQL = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
			PreparedStatement pstmtInsert = conn.prepareStatement(insertSQL);
			pstmtInsert.setInt(1, 3);
			pstmtInsert.setString(2, "Charlie");
			pstmtInsert.setInt(3, 20);
			pstmtInsert.executeUpdate();
			System.out.println("✔ Record inserted successfully.");

			// -------------------------
			// UPDATE operation
			// -------------------------
			String updateSQL = "UPDATE students SET age = ? WHERE id = ?";
			PreparedStatement pstmtUpdate = conn.prepareStatement(updateSQL);
			pstmtUpdate.setInt(1, 21);
			pstmtUpdate.setInt(2, 3);
			pstmtUpdate.executeUpdate();
			System.out.println("✔ Record updated successfully.");

			// -------------------------
			// SELECT operation
			// -------------------------
			String selectSQL = "SELECT * FROM students";
			PreparedStatement pstmtSelect = conn.prepareStatement(selectSQL);
			ResultSet rs = pstmtSelect.executeQuery();
			System.out.println("✔ Records in table:");
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				int age = rs.getInt("age");
				System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
			}

			// -------------------------
			// DELETE operation
			// -------------------------
			String deleteSQL = "DELETE FROM students WHERE id = ?";
			PreparedStatement pstmtDelete = conn.prepareStatement(deleteSQL);
			pstmtDelete.setInt(1, 3);
			pstmtDelete.executeUpdate();
			System.out.println("✔ Record deleted successfully.");

			// Step 3: Close Connection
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
