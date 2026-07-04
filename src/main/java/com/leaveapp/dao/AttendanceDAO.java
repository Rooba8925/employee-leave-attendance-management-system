package com.leaveapp.dao;

import com.leaveapp.model.Attendance;
import com.leaveapp.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the 'attendance' table.
 */
public class AttendanceDAO {

    /** CREATE: mark attendance for an employee on a given date. */
    public boolean markAttendance(Attendance att) {
        String sql = "INSERT INTO attendance (emp_id, att_date, status) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, att.getEmpId());
            ps.setDate(2, att.getAttDate());
            ps.setString(3, att.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Prevents an employee from marking attendance twice on the same day. */
    public boolean isAlreadyMarked(int empId, Date date) {
        String sql = "SELECT attendance_id FROM attendance WHERE emp_id = ? AND att_date = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setDate(2, date);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** READ: attendance history for one employee, most recent first. */
    public List<Attendance> getAttendanceByEmployee(int empId) {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE emp_id = ? ORDER BY att_date DESC";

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

    /** READ: attendance across all employees, for the admin dashboard. */
    public List<Attendance> getAllAttendance() {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT a.*, e.name AS employee_name " +
                     "FROM attendance a JOIN employee e ON a.emp_id = e.emp_id " +
                     "ORDER BY a.att_date DESC";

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

    private Attendance mapRow(ResultSet rs, boolean includeName) throws SQLException {
        Attendance att = new Attendance();
        att.setAttendanceId(rs.getInt("attendance_id"));
        att.setEmpId(rs.getInt("emp_id"));
        att.setAttDate(rs.getDate("att_date"));
        att.setStatus(rs.getString("status"));
        if (includeName) {
            att.setEmployeeName(rs.getString("employee_name"));
        }
        return att;
    }
}
