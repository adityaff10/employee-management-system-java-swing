package com.ems;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class DeBoardEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField idField;
	private JButton deleteButton, fetchButton;
	private JTable table;
	private DefaultTableModel model;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				DeBoardEmployee frame = new DeBoardEmployee();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	@SuppressWarnings("unused")
	public DeBoardEmployee() {
		setTitle("Deboard Employee");
		setIconImage(new ImageIcon(getClass().getResource("/myicon.jpg")).getImage());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel titleLabel = new JLabel("Delete Employee Record");
		titleLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		titleLabel.setBounds(180, 10, 300, 30);
		contentPane.add(titleLabel);

		JLabel lblId = new JLabel("Enter Employee ID:");
		lblId.setBounds(50, 60, 150, 25);
		contentPane.add(lblId);

		idField = new JTextField();
		idField.setBounds(180, 60, 150, 25);
		contentPane.add(idField);
		idField.setColumns(10);

		fetchButton = new JButton("FETCH");
		fetchButton.setBounds(340, 60, 90, 25);
		contentPane.add(fetchButton);

		// Table
		String[] columns = {"ID", "Name", "Salary", "Department", "Position"};
		model = new DefaultTableModel(columns, 0);
		table = new JTable(model);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(50, 100, 480, 150);
		contentPane.add(scrollPane);

		deleteButton = new JButton("CONFIRM DEBOARD");
		deleteButton.setBounds(200, 270, 180, 35);
		contentPane.add(deleteButton);

		JButton backBtn = new JButton("BACK");
		backBtn.setBounds(450, 320, 100, 25);
		contentPane.add(backBtn);

		// FETCH action
		fetchButton.addActionListener(e -> {
			try {
				int id = Integer.parseInt(idField.getText());
				Employee emp = EmployeeDAO.getEmployeeById(id);

				model.setRowCount(0); // clear previous
				if (emp != null) {
					Object[] row = {
						emp.getId(),
						emp.getName(),
						emp.getSalary(),
						emp.getDepartment(),
						emp.getPosition()
					};
					model.addRow(row);
				} else {
					JOptionPane.showMessageDialog(this, "❌ Employee not found.");
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "❗ Invalid ID format.");
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(this, "⚠️ Error: " + ex.getMessage());
			}
		});

		// DELETE action
		deleteButton.addActionListener(e -> {
			try {
				int id = Integer.parseInt(idField.getText());
				boolean deleted = EmployeeDAO.deleteEmployeeById(id);

				if (deleted) {
					JOptionPane.showMessageDialog(this, "✅ Employee deleted successfully!");
					idField.setText("");
					model.setRowCount(0);
				} else {
					JOptionPane.showMessageDialog(this, "❌ Employee not found or already deleted.");
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "❗ Invalid ID format.");
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(this, "⚠️ Error: " + ex.getMessage());
			}
		});

		backBtn.addActionListener(e -> dispose());
	}
}
