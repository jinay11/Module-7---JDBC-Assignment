package PracticalAssignment;

// 11. Write a program that retrieves and displays metadata information about your database using DatabaseMetaData.

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Que11 {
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

			// Step 3: Get DatabaseMetaData object
			DatabaseMetaData metaData = conn.getMetaData();

			// Step 4: Retrieve and display metadata info
			System.out.println("\n--- Database Metadata Information ---");
			System.out.println("Database Product Name: " + metaData.getDatabaseProductName());
			System.out.println("Database Product Version: " + metaData.getDatabaseProductVersion());
			System.out.println("Driver Name: " + metaData.getDriverName());
			System.out.println("Driver Version: " + metaData.getDriverVersion());
			System.out.println("URL: " + metaData.getURL());
			System.out.println("Username: " + metaData.getUserName());

			// Step 5: Retrieve tables
			System.out.println("\n--- Tables in Database ---");
			ResultSet tables = metaData.getTables(null, null, "%", new String[] { "TABLE" });
			while (tables.next()) {
				System.out.println("Table Name: " + tables.getString("TABLE_NAME"));
			}

			// Step 6: Close Connection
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
