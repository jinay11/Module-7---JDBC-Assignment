package PracticalAssignment;

// 6. Create a program that inserts, updates, selects, and deletes data using Statement.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class Que6 {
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

            // INSERT operation
            String insertQuery = "INSERT INTO students (id, name, age) VALUES (1, 'Alice', 22)";
            stmt.executeUpdate(insertQuery);
            System.out.println("✔ Data inserted successfully.");

            // UPDATE operation
            String updateQuery = "UPDATE students SET age = 23 WHERE id = 1";
            stmt.executeUpdate(updateQuery);
            System.out.println("✔ Data updated successfully.");

            // SELECT operation
            String selectQuery = "SELECT * FROM students";
            ResultSet rs = stmt.executeQuery(selectQuery);
            System.out.println("✔ Data selected:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
            }

            // DELETE operation
            String deleteQuery = "DELETE FROM students WHERE id = 1";
            stmt.executeUpdate(deleteQuery);
            System.out.println("✔ Data deleted successfully.");

            // Step 4: Close Connection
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
