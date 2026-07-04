package com.leaveapp.dao;

import com.leaveapp.model.Employee;
import com.leaveapp.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object for the 'employee' table.
 * Handles registration (CREATE) and login validation (READ).
 */
public class EmployeeDAO {

    /**
     * Inserts a new employee with default role EMPLOYEE.
     * Returns false if the insert fails (e.g. duplicate email).
     */
    public boolean registerEmployee(Employee emp) {
        String sql = "INSERT INTO employee (name, email, password, department, role) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getPassword());
            ps.setString(4, emp.getDepartment());
            ps.setString(5, "EMPLOYEE");

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Checks email + password against the database.
     * Returns the matching Employee, or null if no match is found.
     */
    public Employee validateLogin(String email, String password) {
        String sql = "SELECT * FROM employee WHERE email = ? AND password = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Employee emp = new Employee();
                    emp.setEmpId(rs.getInt("emp_id"));
                    emp.setName(rs.getString("name"));
                    emp.setEmail(rs.getString("email"));
                    emp.setDepartment(rs.getString("department"));
                    emp.setRole(rs.getString("role"));
                    return emp;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
