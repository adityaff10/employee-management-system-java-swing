package com.ems;

//DBConnection.java
//│       ├── Home.java
//│       ├── OnboardEmployee.java
//│       ├── DisplayAll.java
//│       ├── SingleEmployee.java
//│       ├── UpdateEmployee.java
//│       └── DeaboardEmployee.java

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.Font;
import java.awt.Color;

public class Home extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Home frame = new Home();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	@SuppressWarnings("unused")
	public Home() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 544, 537);
		setTitle("Employee Management System");
		setIconImage(new ImageIcon(getClass().getResource("/myicon.jpg")).getImage());
		
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTitle = new JLabel("EMS");
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblTitle.setBounds(215, 40, 100, 50);
		contentPane.add(lblTitle);

		// VIEW ALL Employees button
		JButton btnViewAll = new JButton("VIEW ALL Employees");
		btnViewAll.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnViewAll.setBounds(45, 140, 173, 40);
		contentPane.add(btnViewAll);

		// VIEW Employee button
		JButton btnViewOne = new JButton("VIEW Employee");
		btnViewOne.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnViewOne.setBounds(305, 140, 173, 40);
		contentPane.add(btnViewOne);

		// ADD Employee button
		JButton btnAdd = new JButton("ADD Employee");
		btnAdd.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnAdd.setBounds(45, 235, 173, 40);
		contentPane.add(btnAdd);

		// DELETE Employee button
		JButton btnDelete = new JButton("Delete Employee");
		btnDelete.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnDelete.setBounds(305, 235, 173, 40);
		contentPane.add(btnDelete);

		// UPDATE Employee button
		JButton btnUpdate = new JButton("Update Employee");
		btnUpdate.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnUpdate.setBounds(170, 316, 173, 40);
		contentPane.add(btnUpdate);

		// Action Listeners for Navigation (Add real frames later)
		btnViewAll.addActionListener(e -> {
			new DisplayAll().setVisible(true);
			//JOptionPane.showMessageDialog(this, "Redirecting to View All Employees");
			dispose();
		});

		btnViewOne.addActionListener(e -> {
			new SingleEmployee().setVisible(true);
			//JOptionPane.showMessageDialog(this, "Redirecting to View Single Employee");
		});

		btnAdd.addActionListener(e -> {
			new OnBoardEmployee().setVisible(true);
			//JOptionPane.showMessageDialog(this, "Redirecting to Add Employee");
		});

		btnDelete.addActionListener(e -> {
			new DeBoardEmployee().setVisible(true);
			//JOptionPane.showMessageDialog(this, "Redirecting to Delete Employee");
		});

		btnUpdate.addActionListener(e -> {
			new UpdateEmployee().setVisible(true);
			//JOptionPane.showMessageDialog(this, "Redirecting to Update Employee");
		});
	}
}
