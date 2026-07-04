package com.leaveapp.servlet;

import com.leaveapp.dao.LeaveDAO;
import com.leaveapp.model.LeaveRequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;

/**
 * Handles submission of a new leave application (CREATE).
 */
@WebServlet("/applyLeave")
public class ApplyLeaveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("empId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int empId = (int) session.getAttribute("empId");
        String leaveType = request.getParameter("leaveType");
        String fromDate = request.getParameter("fromDate");
        String toDate = request.getParameter("toDate");
        String reason = request.getParameter("reason");

        LeaveRequest leave = new LeaveRequest();
        leave.setEmpId(empId);
        leave.setLeaveType(leaveType);
        leave.setFromDate(Date.valueOf(fromDate));
        leave.setToDate(Date.valueOf(toDate));
        leave.setReason(reason);

        LeaveDAO dao = new LeaveDAO();
        dao.applyLeave(leave);

        response.sendRedirect("viewLeave");
    }
}
