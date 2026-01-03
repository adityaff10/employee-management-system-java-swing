package com.ems;

//What is DAO?
//DAO stands for Data Access Object.
//
// - It's a design pattern in Java (and many other languages) used to separate database logic from the rest of your application code (like UI or business logic).
//
//Why Use a DAO?
//Instead of writing raw SQL directly in your UI (like in Swing forms), you:
//
// - Create a dedicated class (e.g., EmployeeDAO) just for talking to the database
// - Keep all INSERT, SELECT, UPDATE, DELETE operations in one place
// - Make your code clean, reusable, and easier to test

import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    public static int addEmployee(Employee emp) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO Employees (name, salary, department, position) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, emp.getName());
            ps.setDouble(2, emp.getSalary());
            ps.setString(3, emp.getDepartment());
            ps.setString(4, emp.getPosition());
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static Employee getEmployeeById(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Employees WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("salary"),
                    rs.getString("department"),
                    rs.getString("position")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Employees";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("salary"),
                    rs.getString("department"),
                    rs.getString("position")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static int updateEmployee(Employee emp) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE Employees SET name = ?, salary = ?, department = ?, position = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, emp.getName());
            ps.setDouble(2, emp.getSalary());
            ps.setString(3, emp.getDepartment());
            ps.setString(4, emp.getPosition());
            ps.setInt(5, emp.getId());
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static boolean deleteEmployeeById(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM employees WHERE id = ?")) {
            ps.setInt(1, id);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
