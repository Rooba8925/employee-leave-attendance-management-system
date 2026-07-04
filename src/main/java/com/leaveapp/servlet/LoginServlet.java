package com.leaveapp.servlet;

import com.leaveapp.dao.EmployeeDAO;
import com.leaveapp.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Validates login and creates a session (READ + session management).
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        EmployeeDAO dao = new EmployeeDAO();
        Employee emp = dao.validateLogin(email, password);

        if (emp != null) {
            HttpSession session = request.getSession();
            session.setAttribute("empId", emp.getEmpId());
            session.setAttribute("empName", emp.getName());
            session.setAttribute("role", emp.getRole());
            response.sendRedirect("dashboard.jsp");
        } else {
            request.setAttribute("message", "Invalid email or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
