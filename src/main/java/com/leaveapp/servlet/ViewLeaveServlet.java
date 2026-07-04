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
import java.util.List;

/**
 * Shows leave requests (READ).
 * - A normal employee sees only their own requests.
 * - An ADMIN sees every employee's requests, with approve/reject controls.
 */
@WebServlet("/viewLeave")
public class ViewLeaveServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("empId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String role = (String) session.getAttribute("role");
        LeaveDAO dao = new LeaveDAO();
        List<LeaveRequest> leaves;

        if ("ADMIN".equals(role)) {
            leaves = dao.getAllLeaves();
        } else {
            int empId = (int) session.getAttribute("empId");
            leaves = dao.getLeavesByEmployee(empId);
        }

        request.setAttribute("leaves", leaves);
        request.getRequestDispatcher("viewLeave.jsp").forward(request, response);
    }
}
