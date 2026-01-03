package com.ems;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class SingleEmployee extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
    private DefaultTableModel model;
    private JTextField idField;
    private JButton searchButton;

    @SuppressWarnings("unused")
	public SingleEmployee() {
        setTitle("Single Employee");
        setIconImage(new ImageIcon(getClass().getResource("/myicon.jpg")).getImage());
        setBounds(100, 100, 600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Search Employee by ID");
        title.setFont(new Font("Tahoma", Font.BOLD, 15));
        title.setBounds(30, 10, 250, 30);
        add(title);

        JLabel idLabel = new JLabel("Enter ID:");
        idLabel.setBounds(30, 50, 60, 25);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(100, 50, 100, 25);
        add(idField);

        searchButton = new JButton("SEARCH");
        searchButton.setBounds(220, 50, 100, 25);
        add(searchButton);

        searchButton.addActionListener(e -> fetchSingleEmployee());

        // Table setup
        String[] columns = {"ID", "Name", "Salary", "Department", "Position"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        // Zebra striping
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? new Color(230, 240, 255) : new Color(210, 225, 245));
                } else {
                    c.setBackground(new Color(184, 207, 229));
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 90, 520, 100);
        add(scrollPane);

        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(30, 210, 100, 30);
        btnBack.addActionListener(e -> {
            new Home().setVisible(true);
            dispose();
        });
        add(btnBack);
    }

    private void fetchSingleEmployee() {
        String idText = idField.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter an ID.");
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            model.setRowCount(0); // Clear previous results

            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM Employees WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("salary"),
                    rs.getString("department"),
                    rs.getString("position")
                };
                model.addRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "❌ Employee not found.");
            }

            conn.close();
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "⚠️ Invalid ID format.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "⚠️ Error fetching data.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SingleEmployee().setVisible(true));
    }
}
