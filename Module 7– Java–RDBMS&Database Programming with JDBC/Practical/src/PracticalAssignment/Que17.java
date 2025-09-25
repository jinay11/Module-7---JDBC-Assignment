package PracticalAssignment;

//17. Create a simple Swing GUI with input fields for id, fname, lname, and email.

import javax.swing.*;
import java.awt.*;

public class Que17 {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Student Form");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(400, 300);
		frame.setLayout(new GridLayout(5, 2, 10, 10));

		JLabel lblId = new JLabel("ID:");
		JTextField txtId = new JTextField();

		JLabel lblFname = new JLabel("First Name:");
		JTextField txtFname = new JTextField();

		JLabel lblLname = new JLabel("Last Name:");
		JTextField txtLname = new JTextField();

		JLabel lblEmail = new JLabel("Email:");
		JTextField txtEmail = new JTextField();

		JButton btnSubmit = new JButton("Submit");

		frame.add(lblId);
		frame.add(txtId);

		frame.add(lblFname);
		frame.add(txtFname);

		frame.add(lblLname);
		frame.add(txtLname);

		frame.add(lblEmail);
		frame.add(txtEmail);

		frame.add(new JLabel());
		frame.add(btnSubmit);

		frame.setVisible(true);
	}
}
