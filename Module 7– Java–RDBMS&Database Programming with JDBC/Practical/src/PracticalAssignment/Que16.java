package PracticalAssignment;

//16. Implement these queries in Java using JDBC

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Que16 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "1234";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, password);

			// Insert a record
			String insert = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
			PreparedStatement pstmt1 = conn.prepareStatement(insert);
			pstmt1.setInt(1, 5);
			pstmt1.setString(2, "Eva");
			pstmt1.setInt(3, 22);
			pstmt1.executeUpdate();
			System.out.println("Record inserted successfully!");

			// Update a record
			String update = "UPDATE students SET age = ? WHERE id = ?";
			PreparedStatement pstmt2 = conn.prepareStatement(update);
			pstmt2.setInt(1, 25);
			pstmt2.setInt(2, 2);
			pstmt2.executeUpdate();
			System.out.println("Record updated successfully!");

			// Select records
			String select = "SELECT * FROM students WHERE age > ?";
			PreparedStatement pstmt3 = conn.prepareStatement(select);
			pstmt3.setInt(1, 21);
			ResultSet rs = pstmt3.executeQuery();
			System.out.println("\nStudents with age > 21:");
			while (rs.next()) {
				System.out.println(
						"ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Age: " + rs.getInt("age"));
			}

			// Delete a record
			String delete = "DELETE FROM students WHERE id = ?";
			PreparedStatement pstmt4 = conn.prepareStatement(delete);
			pstmt4.setInt(1, 3);
			pstmt4.executeUpdate();
			System.out.println("Record deleted successfully!");

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
