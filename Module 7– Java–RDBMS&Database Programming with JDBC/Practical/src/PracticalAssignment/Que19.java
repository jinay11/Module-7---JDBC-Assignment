package PracticalAssignment;

// 19. On button clicks, the program should interact with the database and perform CRUD operations.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Que19 {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Student CRUD Application");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(500, 400);
		frame.setLayout(new GridLayout(6, 2, 10, 10));

		JLabel lblId = new JLabel("ID:");
		JTextField txtId = new JTextField();

		JLabel lblName = new JLabel("Name:");
		JTextField txtName = new JTextField();

		JLabel lblAge = new JLabel("Age:");
		JTextField txtAge = new JTextField();

		JButton btnInsert = new JButton("Insert");
		JButton btnUpdate = new JButton("Update");
		JButton btnDelete = new JButton("Delete");
		JButton btnDisplay = new JButton("Display");

		JTextArea outputArea = new JTextArea();
		JScrollPane scrollPane = new JScrollPane(outputArea);

		frame.add(lblId);
		frame.add(txtId);
		frame.add(lblName);
		frame.add(txtName);
		frame.add(lblAge);
		frame.add(txtAge);

		frame.add(btnInsert);
		frame.add(btnUpdate);
		frame.add(btnDelete);
		frame.add(btnDisplay);
		frame.add(scrollPane);

		frame.setVisible(true);

		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root";
		String password = "1234";

		btnInsert.addActionListener(e -> {
			try (Connection conn = DriverManager.getConnection(url, user, password)) {
				String sql = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
				PreparedStatement pstmt = conn.prepareStatement(sql);
				pstmt.setInt(1, Integer.parseInt(txtId.getText()));
				pstmt.setString(2, txtName.getText());
				pstmt.setInt(3, Integer.parseInt(txtAge.getText()));
				pstmt.executeUpdate();
				outputArea.setText("✅ Record inserted successfully!");
			} catch (Exception ex) {
				outputArea.setText("Error: " + ex.getMessage());
			}
		});

		btnUpdate.addActionListener(e -> {
			try (Connection conn = DriverManager.getConnection(url, user, password)) {
				String sql = "UPDATE students SET name = ?, age = ? WHERE id = ?";
				PreparedStatement pstmt = conn.prepareStatement(sql);
				pstmt.setString(1, txtName.getText());
				pstmt.setInt(2, Integer.parseInt(txtAge.getText()));
				pstmt.setInt(3, Integer.parseInt(txtId.getText()));
				int rows = pstmt.executeUpdate();
				outputArea.setText(rows > 0 ? "✅ Record updated successfully!" : "⚠ No record found!");
			} catch (Exception ex) {
				outputArea.setText("Error: " + ex.getMessage());
			}
		});

		btnDelete.addActionListener(e -> {
			try (Connection conn = DriverManager.getConnection(url, user, password)) {
				String sql = "DELETE FROM students WHERE id = ?";
				PreparedStatement pstmt = conn.prepareStatement(sql);
				pstmt.setInt(1, Integer.parseInt(txtId.getText()));
				int rows = pstmt.executeUpdate();
				outputArea.setText(rows > 0 ? "✅ Record deleted successfully!" : "⚠ No record found!");
			} catch (Exception ex) {
				outputArea.setText("Error: " + ex.getMessage());
			}
		});

		btnDisplay.addActionListener(e -> {
			try (Connection conn = DriverManager.getConnection(url, user, password)) {
				String sql = "SELECT * FROM students";
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery();
				StringBuilder sb = new StringBuilder("--- Students Table ---\n");
				while (rs.next()) {
					sb.append("ID: ").append(rs.getInt("id")).append(", Name: ").append(rs.getString("name"))
							.append(", Age: ").append(rs.getInt("age")).append("\n");
				}
				outputArea.setText(sb.toString());
			} catch (Exception ex) {
				outputArea.setText("Error: " + ex.getMessage());
			}
		});
	}
}
