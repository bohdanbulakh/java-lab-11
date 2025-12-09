package org.example;

import java.io.IOException;
import java.sql.*;

public class DatabaseService {

    public void getAllEmployees() {
        String sql = "SELECT e.id, e.surname, e.name, e.position, d.name as dept_name " +
                "FROM employees e LEFT JOIN departments d ON e.department_id = d.id";

        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- All Employees ---");
            while (rs.next()) {
                System.out.printf("ID: %d | %s %s | Position: %s | Dept: %s%n",
                        rs.getInt("id"),
                        rs.getString("surname"),
                        rs.getString("name"),
                        rs.getString("position"),
                        rs.getString("dept_name"));
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }

    public void getAllTasks() {
        String sql = "SELECT t.id, t.description, e.surname " +
                "FROM tasks t LEFT JOIN employees e ON t.employee_id = e.id";

        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- All Tasks ---");
            while (rs.next()) {
                System.out.printf("Task ID: %d | Desc: %s | Assigned to: %s%n",
                        rs.getInt("id"),
                        rs.getString("description"),
                        rs.getString("surname"));
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }

    public void getEmployeesByDepartment(String deptName) {
        String sql = "SELECT e.id, e.surname, e.name FROM employees e " +
                "JOIN departments d ON e.department_id = d.id WHERE d.name = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, deptName);
            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\n--- Employees in " + deptName + " ---");
                while (rs.next()) {
                    System.out.printf("ID: %d | %s %s%n",
                            rs.getInt("id"), rs.getString("surname"), rs.getString("name"));
                }
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }

    public void addTask(String description, int employeeId) {
        String sql = "INSERT INTO tasks (description, employee_id) VALUES (?, ?)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, description);
            pstmt.setInt(2, employeeId);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Task added successfully.");
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }

    public void getTasksByEmployee(int employeeId) {
        String sql = "SELECT description FROM tasks WHERE employee_id = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeId);
            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\n--- Tasks for Employee ID " + employeeId + " ---");
                while (rs.next()) {
                    System.out.println("- " + rs.getString("description"));
                }
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int employeeId) {
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeId);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Employee not found.");
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }
}