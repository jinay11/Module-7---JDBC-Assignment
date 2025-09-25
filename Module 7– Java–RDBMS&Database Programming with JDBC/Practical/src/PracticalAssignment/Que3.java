package PracticalAssignment;

// 3. Identify which driver your Java program uses to connect to MySQL.

public class Que3 {
	public static void main(String[] args) {
		
//		The Java program uses the MySQL JDBC Driver.
//
//		The driver class explicitly loaded in the program is:

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


//		com.mysql.cj.jdbc.Driver is the official MySQL Connector/J driver provided by Oracle/MySQL.
//
//		It acts as a Type 4 (Pure Java) JDBC Driver, which means:
//
//		It is implemented entirely in Java.
//
//		It directly converts JDBC calls into the MySQL protocol without needing native libraries.
	}
}
