package PracticalAssignment;

// 12. Display database name, version, list of tables, and supported SQL features

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Que12 {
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

	            // Step 4: Display Database Information
	            System.out.println("\n--- Database Information ---");
	            System.out.println("Database Name: " + metaData.getDatabaseProductName());
	            System.out.println("Database Version: " + metaData.getDatabaseProductVersion());

	            // Step 5: Display List of Tables
	            System.out.println("\n--- List of Tables ---");
	            ResultSet tables = metaData.getTables(null, null, "%", new String[] {"TABLE"});
	            while (tables.next()) {
	                System.out.println("Table: " + tables.getString("TABLE_NAME"));
	            }

	            // Step 6: Display Supported SQL Features
	            System.out.println("\n--- Supported SQL Features ---");
	            System.out.println("Supports Stored Procedures: " + metaData.supportsStoredProcedures());
	            System.out.println("Supports Batch Updates: " + metaData.supportsBatchUpdates());
	            System.out.println("Supports Transactions: " + metaData.supportsTransactions());
	            System.out.println("Supports Union: " + metaData.supportsUnion());
	            System.out.println("Supports Group By: " + metaData.supportsGroupBy());
	            System.out.println("Supports Outer Joins: " + metaData.supportsOuterJoins());

	            // Step 7: Close Connection
	            conn.close();
	            System.out.println("\nConnection closed.");
	        } 
	        catch (ClassNotFoundException e) {
	            System.out.println("JDBC Driver not found!");
	            e.printStackTrace();
	        } 
	        catch (SQLException e) {
	            System.out.println("Database error!");
	            e.printStackTrace();
	        }
	    }
}
