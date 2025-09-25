package PracticalAssignment;

// 13. Write a program that retrieves and displays column names, types, and count of a ResultSet using ResultSetMetaData.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class Que13 {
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

			// Step 4: Execute Query
			String sql = "SELECT * FROM students";
			ResultSet rs = stmt.executeQuery(sql);

			// Step 5: Get ResultSetMetaData
			ResultSetMetaData rsmd = rs.getMetaData();

			// Step 6: Display column details
			int columnCount = rsmd.getColumnCount();
			System.out.println("\n--- ResultSet Metadata ---");
			System.out.println("Total Columns: " + columnCount);

			for (int i = 1; i <= columnCount; i++) {
				System.out.println(
						"Column " + i + ": " + rsmd.getColumnName(i) + " | Type: " + rsmd.getColumnTypeName(i));
			}

			// Step 7: Close Connection
			conn.close();
			System.out.println("\nConnection closed.");
		} catch (ClassNotFoundException e) {
			System.out.println("JDBC Driver not found!");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("Database error!");
			e.printStackTrace();
		}
	}
}
