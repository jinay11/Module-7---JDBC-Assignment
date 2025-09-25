package PracticalAssignment;

//18. Implement CRUD operations (Insert, Update, Select, Delete) using JDBC and MySQL

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Que18 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "1234";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, password);

			// Insert Operation
			String insert = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
			PreparedStatement pstmt1 = conn.prepareStatement(insert);
			pstmt1.setInt(1, 6);
			pstmt1.setString(2, "Frank");
			pstmt1.setInt(3, 23);
			pstmt1.executeUpdate();
			System.out.println("Record inserted successfully!");

			// Update Operation
			String update = "UPDATE students SET age = ? WHERE id = ?";
			PreparedStatement pstmt2 = conn.prepareStatement(update);
			pstmt2.setInt(1, 26);
			pstmt2.setInt(2, 2);
			pstmt2.executeUpdate();
			System.out.println("Record updated successfully!");

			// Select Operation
			String select = "SELECT * FROM students";
			PreparedStatement pstmt3 = conn.prepareStatement(select);
			ResultSet rs = pstmt3.executeQuery();
			System.out.println("\n--- Students Table ---");
			while (rs.next()) {
				System.out.println(
						"ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Age: " + rs.getInt("age"));
			}

			// Delete Operation
			String delete = "DELETE FROM students WHERE id = ?";
			PreparedStatement pstmt4 = conn.prepareStatement(delete);
			pstmt4.setInt(1, 1);
			pstmt4.executeUpdate();
			System.out.println("\nRecord deleted successfully!");

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
