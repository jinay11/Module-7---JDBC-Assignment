package PracticalAssignment;

//14. Use a SELECT query to display metadata for a specific table

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class Que14 {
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

			// Step 3: Execute SELECT query on specific table (students)
			String sql = "SELECT * FROM students";
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql);

			// Step 4: Get ResultSetMetaData
			ResultSetMetaData rsmd = rs.getMetaData();

			// Step 5: Display column details
			int columnCount = rsmd.getColumnCount();
			System.out.println("\n--- Metadata for 'students' Table ---");
			System.out.println("Total Columns: " + columnCount);

			for (int i = 1; i <= columnCount; i++) {
				System.out.println("Column " + i + ": " + rsmd.getColumnName(i) + " | Type: "
						+ rsmd.getColumnTypeName(i) + " | Size: " + rsmd.getColumnDisplaySize(i));
			}

			// Step 6: Close connection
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
