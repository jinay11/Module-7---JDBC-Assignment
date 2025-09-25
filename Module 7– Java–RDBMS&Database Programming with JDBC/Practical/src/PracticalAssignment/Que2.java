package PracticalAssignment;

//Demonstration of Loading JDBC Driver & Establishing a Connection

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Que2 {
	public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root"; 
        String password = "1234"; 

        try {
            // Step 1: Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("JDBC Driver Loaded Successfully!");

            // Step 2: Establish Connection
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connection Established!");

            // Step 3: Close Connection
            conn.close();
            System.out.println("Connection Closed.");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Failed to connect to database.");
            e.printStackTrace();
        }
    }
}
