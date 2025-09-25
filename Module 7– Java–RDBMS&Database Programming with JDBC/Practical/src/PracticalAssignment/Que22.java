package PracticalAssignment;

//22. Demonstrate how to pass IN parameters and retrieve OUT parameters

import java.sql.*;

public class Que22 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "1234";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, password);

			// Prepare CallableStatement
			CallableStatement cstmt = conn.prepareCall("{CALL GetEmployeeFullName(?, ?)}");

			// Set IN parameter (employee ID)
			cstmt.setInt(1, 2);

			// Register OUT parameter
			cstmt.registerOutParameter(2, Types.VARCHAR);

			// Execute stored procedure
			cstmt.execute();

			// Retrieve OUT parameter
			String empName = cstmt.getString(2);
			System.out.println("Employee Full Name: " + empName);

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
