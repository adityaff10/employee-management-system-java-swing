package com.ems;

import java.awt.Component;
import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.awt.Font;

public class DisplayAll extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private DefaultTableModel model;
	private JLabel lblNewLabel;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				DisplayAll frame = new DisplayAll();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	@SuppressWarnings("unused")
	public DisplayAll() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 400);
		setTitle("All Employees");
		setIconImage(new ImageIcon(getClass().getResource("/myicon.jpg")).getImage());

		contentPane = new JPanel();
		contentPane.setLayout(null);
		setContentPane(contentPane);

		// Table column headers
		String[] columns = {"ID", "Name", "Salary", "Department", "Position"};
		model = new DefaultTableModel(columns, 0);
		table = new JTable(model);

		// Zebra striping (alternating row colors)
		table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
		    /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
		    public Component getTableCellRendererComponent(JTable table, Object value,
		            boolean isSelected, boolean hasFocus, int row, int column) {

		        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
		        //table.setRowHeight(25);

		        if (!isSelected) {
		            if (row % 2 == 0) {
		                c.setBackground(new java.awt.Color(230, 240, 255)); // Light Gray
		            } else {
		                c.setBackground(new java.awt.Color(210, 225, 245)); // Slightly Darker Gray
		            }
		        } else {
		            c.setBackground(table.getSelectionBackground());
		        }

		        return c;
		    }
		});


		// Scroll pane for JTable
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(30, 48, 520, 250);
		contentPane.add(scrollPane);

		// BACK button
		JButton btnBack = new JButton("BACK");
		btnBack.setBounds(30, 323, 100, 30);
		btnBack.addActionListener(e -> {
			new Home().setVisible(true);
			dispose();
		});
		contentPane.add(btnBack);
		
		lblNewLabel = new JLabel("List of All Employees");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBounds(30, 10, 185, 28);
		contentPane.add(lblNewLabel);

		// Load data from DB
		fetchEmployees();
	}

	private void fetchEmployees() {
		try {
			Connection conn = DBConnection.getConnection();
			String query = "SELECT * FROM Employees";
			PreparedStatement ps = conn.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Object[] row = {
					rs.getInt("id"),
					rs.getString("name"),
					rs.getDouble("salary"),
					rs.getString("department"),
					rs.getString("position")
				};
				model.addRow(row);
			}

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "❌ Error loading employee data");
		}
	}
}
