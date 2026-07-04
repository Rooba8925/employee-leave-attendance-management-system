<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    if (session.getAttribute("empId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    String empName = (String) session.getAttribute("empName");
    String role = (String) session.getAttribute("role");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard - Employee Leave & Attendance System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <span>Welcome, <%= empName %> (<%= role %>)</span>
        <a href="logout" class="btn btn-small">Logout</a>
    </div>

    <div class="center-box">
        <h2>Dashboard</h2>
        <div class="btn-grid">
            <a class="btn" href="applyLeave.jsp">Apply for Leave</a>
            <a class="btn" href="viewLeave">View / Manage Leave Requests</a>
            <a class="btn" href="attendance.jsp">Attendance</a>
        </div>

        <% if ("ADMIN".equals(role)) { %>
            <p class="hint">As an ADMIN, "View / Manage Leave Requests" shows every employee's requests with Approve/Reject controls.</p>
        <% } %>
    </div>
</body>
</html>
