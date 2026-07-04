package com.leaveapp.servlet;

import com.leaveapp.dao.AttendanceDAO;
import com.leaveapp.model.Attendance;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * Shows attendance history (READ).
 * - Employee sees their own history.
 * - ADMIN sees everyone's history.
 */
@WebServlet("/viewAttendance")
public class ViewAttendanceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("empId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String role = (String) session.getAttribute("role");
        AttendanceDAO dao = new AttendanceDAO();
        List<Attendance> attendanceList;

        if ("ADMIN".equals(role)) {
            attendanceList = dao.getAllAttendance();
        } else {
            int empId = (int) session.getAttribute("empId");
            attendanceList = dao.getAttendanceByEmployee(empId);
        }

        request.setAttribute("attendanceList", attendanceList);
        request.getRequestDispatcher("attendance.jsp").forward(request, response);
    }
}
