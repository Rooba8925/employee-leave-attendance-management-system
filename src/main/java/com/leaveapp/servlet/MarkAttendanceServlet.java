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
import java.sql.Date;

/**
 * Lets a logged-in employee mark today's attendance as PRESENT (CREATE).
 * A given employee can only mark attendance once per day.
 */
@WebServlet("/markAttendance")
public class MarkAttendanceServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("empId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int empId = (int) session.getAttribute("empId");
        Date today = new Date(System.currentTimeMillis());

        AttendanceDAO dao = new AttendanceDAO();

        if (!dao.isAlreadyMarked(empId, today)) {
            Attendance att = new Attendance();
            att.setEmpId(empId);
            att.setAttDate(today);
            att.setStatus("PRESENT");
            dao.markAttendance(att);
        }

        response.sendRedirect("viewAttendance");
    }
}
