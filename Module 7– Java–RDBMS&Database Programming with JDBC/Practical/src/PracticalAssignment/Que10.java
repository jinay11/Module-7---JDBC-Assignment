package PracticalAssignment;

//Demonstrate how to navigate through the ResultSet using methods like next(),
//previous(), etc

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Que10 {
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

			// Step 3: Create Statement with scrollable ResultSet
			Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

			// Step 4: Execute SELECT query
			String sql = "SELECT * FROM students";
			ResultSet rs = stmt.executeQuery(sql);

			// Step 5: Demonstrate navigation
			System.out.println("\n--- Using next() ---");
			while (rs.next()) {
				System.out.println(
						"ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Age: " + rs.getInt("age"));
			}

			System.out.println("\n--- Using previous() ---");
			while (rs.previous()) {
				System.out.println(
						"ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Age: " + rs.getInt("age"));
			}

			if (rs.first()) {
				System.out.println("\n--- First Record ---");
				System.out.println(
						"ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Age: " + rs.getInt("age"));
			}

			if (rs.last()) {
				System.out.println("\n--- Last Record ---");
				System.out.println(
						"ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Age: " + rs.getInt("age"));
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
