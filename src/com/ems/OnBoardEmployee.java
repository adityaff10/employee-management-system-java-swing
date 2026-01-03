package com.ems;

import java.awt.*;
import javax.swing.*;

public class OnBoardEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nameField;
	private JTextField salaryField;
	private JTextField deptField;
	private JTextField positionField;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				OnBoardEmployee frame = new OnBoardEmployee();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	@SuppressWarnings("unused")
	public OnBoardEmployee() {
		setTitle("Onboard New Employee");
		setIconImage(new ImageIcon(getClass().getResource("/myicon.jpg")).getImage());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 400);
		contentPane = new JPanel();
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTitle = new JLabel("Employee Onboarding");
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitle.setBounds(140, 20, 250, 30);
		contentPane.add(lblTitle);

		JLabel lblName = new JLabel("Name:");
		lblName.setBounds(50, 80, 100, 25);
		contentPane.add(lblName);

		nameField = new JTextField();
		nameField.setBounds(160, 80, 250, 25);
		contentPane.add(nameField);

		JLabel lblSalary = new JLabel("Salary:");
		lblSalary.setBounds(50, 120, 100, 25);
		contentPane.add(lblSalary);

		salaryField = new JTextField();
		salaryField.setBounds(160, 120, 250, 25);
		contentPane.add(salaryField);

		JLabel lblDept = new JLabel("Department:");
		lblDept.setBounds(50, 160, 100, 25);
		contentPane.add(lblDept);

		deptField = new JTextField();
		deptField.setBounds(160, 160, 250, 25);
		contentPane.add(deptField);

		JLabel lblPosition = new JLabel("Position:");
		lblPosition.setBounds(50, 200, 100, 25);
		contentPane.add(lblPosition);

		positionField = new JTextField();
		positionField.setBounds(160, 200, 250, 25);
		contentPane.add(positionField);

		JButton btnOnboard = new JButton("Onboard");
		btnOnboard.setBounds(192, 254, 119, 45);
		contentPane.add(btnOnboard);

		JButton btnBack = new JButton("Back");
		btnBack.setBounds(10, 323, 100, 30);
		contentPane.add(btnBack);

		// Event: Add Employee
		btnOnboard.addActionListener(e -> {
			String name = nameField.getText();
			String salaryText = salaryField.getText();
			String dept = deptField.getText();
			String position = positionField.getText();

			try {
				double salary = Double.parseDouble(salaryText);
				Employee emp = new Employee(name, salary, dept, position);
				int result = EmployeeDAO.addEmployee(emp);
				if (result > 0) {
				    JOptionPane.showMessageDialog(this, "✅ Employee onboarded successfully!");
				    nameField.setText("");
				    salaryField.setText("");
				    deptField.setText("");
				    positionField.setText("");
				} else {
				    JOptionPane.showMessageDialog(this, "❌ Failed to add employee!");
				}

			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "❗ Salary must be a number.");
			} catch (Exception ex) {
				ex.printStackTrace();
				JOptionPane.showMessageDialog(this, "⚠️ Error: " + ex.getMessage());
			}
		});

		// Event: Back (just closes window for now, or return to Home if coded)
		btnBack.addActionListener(e -> {
			dispose();
			// new Home().setVisible(true); // Optional: go back to home screen
		});
	}
}
