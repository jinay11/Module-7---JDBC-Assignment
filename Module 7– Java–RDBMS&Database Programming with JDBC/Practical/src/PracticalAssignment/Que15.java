package PracticalAssignment;

//15. Write SQL queries for basic CRUD operations

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Que15 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "1234";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, password);

			String insert = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
			PreparedStatement pstmt1 = conn.prepareStatement(insert);
			pstmt1.setInt(1, 4);
			pstmt1.setString(2, "David");
			pstmt1.setInt(3, 20);
			pstmt1.executeUpdate();

			String update = "UPDATE students SET age = ? WHERE id = ?";
			PreparedStatement pstmt2 = conn.prepareStatement(update);
			pstmt2.setInt(1, 24);
			pstmt2.setInt(2, 2);
			pstmt2.executeUpdate();

			String select = "SELECT * FROM students WHERE age > ?";
			PreparedStatement pstmt3 = conn.prepareStatement(select);
			pstmt3.setInt(1, 21);
			ResultSet rs = pstmt3.executeQuery();
			while (rs.next()) {
				System.out.println(
						"ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Age: " + rs.getInt("age"));
			}

			String delete = "DELETE FROM students WHERE id = ?";
			PreparedStatement pstmt4 = conn.prepareStatement(delete);
			pstmt4.setInt(1, 3);
			pstmt4.executeUpdate();

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
