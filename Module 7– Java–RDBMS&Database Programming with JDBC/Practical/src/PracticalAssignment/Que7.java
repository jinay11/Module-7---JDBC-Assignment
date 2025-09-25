package PracticalAssignment;

// 7. Modify the program to use PreparedStatement for parameterized queries.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Que7 {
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

	            // INSERT operation
	            String insertQuery = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
	            PreparedStatement pstmtInsert = conn.prepareStatement(insertQuery);
	            pstmtInsert.setInt(1, 2);
	            pstmtInsert.setString(2, "Bob");
	            pstmtInsert.setInt(3, 21);
	            pstmtInsert.executeUpdate();
	            System.out.println("✔ Data inserted successfully.");

	            // UPDATE operation
	            String updateQuery = "UPDATE students SET age = ? WHERE id = ?";
	            PreparedStatement pstmtUpdate = conn.prepareStatement(updateQuery);
	            pstmtUpdate.setInt(1, 22);
	            pstmtUpdate.setInt(2, 2);
	            pstmtUpdate.executeUpdate();
	            System.out.println("✔ Data updated successfully.");

	            // SELECT operation
	            String selectQuery = "SELECT * FROM students WHERE id = ?";
	            PreparedStatement pstmtSelect = conn.prepareStatement(selectQuery);
	            pstmtSelect.setInt(1, 2);
	            ResultSet rs = pstmtSelect.executeQuery();
	            System.out.println("✔ Data selected:");
	            while (rs.next()) {
	                int id = rs.getInt("id");
	                String name = rs.getString("name");
	                int age = rs.getInt("age");
	                System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
	            }

	            // DELETE operation
	            String deleteQuery = "DELETE FROM students WHERE id = ?";
	            PreparedStatement pstmtDelete = conn.prepareStatement(deleteQuery);
	            pstmtDelete.setInt(1, 2);
	            pstmtDelete.executeUpdate();
	            System.out.println("✔ Data deleted successfully.");

	            // Step 3: Close Connection
	            conn.close();
	            System.out.println("Connection closed.");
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
