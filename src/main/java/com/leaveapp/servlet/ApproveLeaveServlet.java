package com.leaveapp.servlet;

import com.leaveapp.dao.LeaveDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Lets an ADMIN approve or reject a pending leave request (UPDATE).
 * Example call: approveLeave?leaveId=3&status=APPROVED
 */
@WebServlet("/approveLeave")
public class ApproveLeaveServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        int leaveId = Integer.parseInt(request.getParameter("leaveId"));
        String status = request.getParameter("status"); // APPROVED or REJECTED

        LeaveDAO dao = new LeaveDAO();
        dao.updateLeaveStatus(leaveId, status);

        response.sendRedirect("viewLeave");
    }
}
