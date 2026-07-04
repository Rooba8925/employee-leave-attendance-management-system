<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    if (session.getAttribute("empId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    String role = (String) session.getAttribute("role");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Attendance</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <span>Welcome, <%= session.getAttribute("empName") %> (<%= role %>)</span>
        <a href="dashboard.jsp" class="btn btn-small">Dashboard</a>
    </div>

    <div class="center-box wide">
        <h2><%= "ADMIN".equals(role) ? "All Employee Attendance" : "My Attendance" %></h2>

        <% if (!"ADMIN".equals(role)) { %>
        <form action="markAttendance" method="post" class="inline-form">
            <button type="submit" class="btn">Mark Today's Attendance</button>
        </form>
        <% } %>

        <c:if test="${empty attendanceList}">
            <p class="hint">No attendance records yet.</p>
        </c:if>

        <c:if test="${not empty attendanceList}">
        <table>
            <tr>
                <c:if test="${role == 'ADMIN'}"><th>Employee</th></c:if>
                <th>Date</th>
                <th>Status</th>
            </tr>
            <c:forEach var="att" items="${attendanceList}">
                <tr>
                    <c:if test="${role == 'ADMIN'}"><td>${att.employeeName}</td></c:if>
                    <td>${att.attDate}</td>
                    <td><span class="status status-PRESENT">${att.status}</span></td>
                </tr>
            </c:forEach>
        </table>
        </c:if>
    </div>
</body>
</html>
