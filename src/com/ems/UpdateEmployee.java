package com.ems;

import java.awt.*;
import javax.swing.*;

public class UpdateEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField idField, nameField, salaryField, deptField, positionField;
	private JButton fetchBtn, updateBtn;
	private JTextField fetchedIdField;


	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				UpdateEmployee frame = new UpdateEmployee();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	@SuppressWarnings("unused")
	public UpdateEmployee() {
		setTitle("Update Employee");
		setIconImage(new ImageIcon(getClass().getResource("/myicon.jpg")).getImage());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 450);
		getContentPane().setLayout(null);

		// TITLE
		JLabel titleLabel = new JLabel("Update Employee Details");
		titleLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		titleLabel.setBounds(120, 20, 300, 30);
		getContentPane().add(titleLabel);

		// Enter ID + Fetch
		JLabel lblId = new JLabel("Enter ID:");
		lblId.setBounds(50, 70, 100, 25);
		getContentPane().add(lblId);

		idField = new JTextField();
		idField.setBounds(160, 70, 180, 25);
		getContentPane().add(idField);

		fetchBtn = new JButton("Fetch");
		fetchBtn.setBounds(350, 70, 80, 25);
		getContentPane().add(fetchBtn);

		// Fetched ID (Read-only)
		JLabel lblFetchedId = new JLabel("ID:");
		lblFetchedId.setBounds(50, 110, 100, 25);
		getContentPane().add(lblFetchedId);

		fetchedIdField = new JTextField();
		fetchedIdField.setBounds(160, 110, 250, 25);
		fetchedIdField.setEditable(false);
		getContentPane().add(fetchedIdField);

		// Name
		JLabel lblName = new JLabel("Name:");
		lblName.setBounds(50, 150, 100, 25);
		getContentPane().add(lblName);

		nameField = new JTextField();
		nameField.setBounds(160, 150, 250, 25);
		getContentPane().add(nameField);

		// Salary
		JLabel lblSalary = new JLabel("Salary:");
		lblSalary.setBounds(50, 190, 100, 25);
		getContentPane().add(lblSalary);

		salaryField = new JTextField();
		salaryField.setBounds(160, 190, 250, 25);
		getContentPane().add(salaryField);

		// Department
		JLabel lblDept = new JLabel("Department:");
		lblDept.setBounds(50, 230, 100, 25);
		getContentPane().add(lblDept);

		deptField = new JTextField();
		deptField.setBounds(160, 230, 250, 25);
		getContentPane().add(deptField);

		// Position
		JLabel lblPosition = new JLabel("Position:");
		lblPosition.setBounds(50, 270, 100, 25);
		getContentPane().add(lblPosition);

		positionField = new JTextField();
		positionField.setBounds(160, 270, 250, 25);
		getContentPane().add(positionField);

		// Buttons
		updateBtn = new JButton("Update");
		updateBtn.setBounds(310, 320, 100, 30);
		getContentPane().add(updateBtn);

		JButton backBtn = new JButton("Back");
		backBtn.setBounds(10, 370, 100, 30);
		getContentPane().add(backBtn);


		// Disable update fields until fetched
		enableEditing(false);

		// Action: Fetch employee details
		fetchBtn.addActionListener(e -> {
			try {
				int id = Integer.parseInt(idField.getText());
				Employee emp = EmployeeDAO.getEmployeeById(id);
				if (emp != null) {
					fetchedIdField.setText(String.valueOf(emp.getId()));
					nameField.setText(emp.getName());
					salaryField.setText(String.valueOf(emp.getSalary()));
					deptField.setText(emp.getDepartment());
					positionField.setText(emp.getPosition());
					enableEditing(true);
				} else {
					JOptionPane.showMessageDialog(this, "❌ Employee not found.");
				}
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(this, "⚠️ Error: " + ex.getMessage());
			}
		});

		// Action: Update in DB
		updateBtn.addActionListener(e -> {
			try {
				int id = Integer.parseInt(idField.getText());
				String name = nameField.getText();
				double salary = Double.parseDouble(salaryField.getText());
				String dept = deptField.getText();
				String position = positionField.getText();

				Employee emp = new Employee(id, name, salary, dept, position);
				int updated = EmployeeDAO.updateEmployee(emp);

				if (updated > 0) {
					JOptionPane.showMessageDialog(this, "✅ Employee updated successfully!");
					enableEditing(false);
					clearFields();
				} else {
					JOptionPane.showMessageDialog(this, "❌ Update failed.");
				}

			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "❗ Salary must be a number.");
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(this, "⚠️ Error: " + ex.getMessage());
			}
		});

		backBtn.addActionListener(e -> dispose());
	}

	// Utility methods
	private void enableEditing(boolean enabled) {
		nameField.setEnabled(enabled);
		salaryField.setEnabled(enabled);
		deptField.setEnabled(enabled);
		positionField.setEnabled(enabled);
		updateBtn.setEnabled(enabled);
	}

	private void clearFields() {
		idField.setText("");
		fetchedIdField.setText("");
		nameField.setText("");
		salaryField.setText("");
		deptField.setText("");
		positionField.setText("");
	}
}
