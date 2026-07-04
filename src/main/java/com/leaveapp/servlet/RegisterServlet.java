package com.leaveapp.servlet;

import com.leaveapp.dao.EmployeeDAO;
import com.leaveapp.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Handles new employee registration (CREATE).
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String department = request.getParameter("department");

        Employee emp = new Employee();
        emp.setName(name);
        emp.setEmail(email);
        emp.setPassword(password);
        emp.setDepartment(department);

        EmployeeDAO dao = new EmployeeDAO();
        boolean success = dao.registerEmployee(emp);

        if (success) {
            request.setAttribute("message", "Registration successful! Please login below.");
        } else {
            request.setAttribute("message", "Registration failed. That email may already be registered.");
        }

        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}
