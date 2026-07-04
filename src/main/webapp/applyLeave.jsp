<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    if (session.getAttribute("empId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Apply for Leave</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <span>Welcome, <%= session.getAttribute("empName") %></span>
        <a href="dashboard.jsp" class="btn btn-small">Dashboard</a>
    </div>

    <div class="center-box">
        <h2>Apply for Leave</h2>

        <form action="applyLeave" method="post">
            <label>Leave Type</label>
            <select name="leaveType" required>
                <option value="Sick Leave">Sick Leave</option>
                <option value="Casual Leave">Casual Leave</option>
                <option value="Earned Leave">Earned Leave</option>
            </select>

            <label>From Date</label>
            <input type="date" name="fromDate" required>

            <label>To Date</label>
            <input type="date" name="toDate" required>

            <label>Reason</label>
            <textarea name="reason" rows="4" required></textarea>

            <button type="submit" class="btn">Submit Application</button>
        </form>
    </div>
</body>
</html>
