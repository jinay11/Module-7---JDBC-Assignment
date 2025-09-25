package PracticalAssignment;

// Write a Java program to establish a connection to a database and print a confirmation message upon successful connection.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Que5 {
	public static void main(String[] args) {
        // Database details
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";  
        String password = "1234";

        try {
            // Step 1: Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("JDBC Driver loaded successfully.");

            // Step 2: Establish Connection
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Database connection established successfully!");

            // Step 3: Close Connection
            conn.close();
            System.out.println("Connection closed.");
        } 
        catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found!");
            e.printStackTrace();
        } 
        catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
