package com.leaveapp.dao;

import com.leaveapp.model.LeaveRequest;
import com.leaveapp.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the 'leave_request' table.
 * Covers Create (apply), Read (view by employee / view all for admin),
 * and Update (approve / reject) operations.
 */
public class LeaveDAO {

    /** CREATE: employee applies for leave, status defaults to PENDING. */
    public boolean applyLeave(LeaveRequest leave) {
        String sql = "INSERT INTO leave_request (emp_id, leave_type, from_date, to_date, reason, status) " +
                     "VALUES (?, ?, ?, ?, ?, 'PENDING')";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, leave.getEmpId());
            ps.setString(2, leave.getLeaveType());
            ps.setDate(3, leave.getFromDate());
            ps.setDate(4, leave.getToDate());
            ps.setString(5, leave.getReason());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** READ: all leave requests submitted by one employee, most recent first. */
    public List<LeaveRequest> getLeavesByEmployee(int empId) {
        List<LeaveRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM leave_request WHERE emp_id = ? ORDER BY applied_on DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs, false));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /** READ: all leave requests across all employees, for the admin dashboard. */
    public List<LeaveRequest> getAllLeaves() {
        List<LeaveRequest> list = new ArrayList<>();
        String sql = "SELECT lr.*, e.name AS employee_name " +
                     "FROM leave_request lr JOIN employee e ON lr.emp_id = e.emp_id " +
                     "ORDER BY lr.applied_on DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs, true));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /** UPDATE: admin approves or rejects a leave request. */
    public boolean updateLeaveStatus(int leaveId, String status) {
        String sql = "UPDATE leave_request SET status = ? WHERE leave_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, leaveId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Helper to build a LeaveRequest object from a ResultSet row. */
    private LeaveRequest mapRow(ResultSet rs, boolean includeName) throws SQLException {
        LeaveRequest leave = new LeaveRequest();
        leave.setLeaveId(rs.getInt("leave_id"));
        leave.setEmpId(rs.getInt("emp_id"));
        leave.setLeaveType(rs.getString("leave_type"));
        leave.setFromDate(rs.getDate("from_date"));
        leave.setToDate(rs.getDate("to_date"));
        leave.setReason(rs.getString("reason"));
        leave.setStatus(rs.getString("status"));
        leave.setAppliedOn(rs.getTimestamp("applied_on"));
        if (includeName) {
            leave.setEmployeeName(rs.getString("employee_name"));
        }
        return leave;
    }
}
