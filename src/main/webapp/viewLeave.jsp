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
    <title>Leave Requests</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <span>Welcome, <%= session.getAttribute("empName") %> (<%= role %>)</span>
        <a href="dashboard.jsp" class="btn btn-small">Dashboard</a>
    </div>

    <div class="center-box wide">
        <h2><%= "ADMIN".equals(role) ? "All Employee Leave Requests" : "My Leave Requests" %></h2>

        <c:if test="${empty leaves}">
            <p class="hint">No leave requests found yet.</p>
        </c:if>

        <c:if test="${not empty leaves}">
        <table>
            <tr>
                <c:if test="${role == 'ADMIN'}"><th>Employee</th></c:if>
                <th>Leave Type</th>
                <th>From</th>
                <th>To</th>
                <th>Reason</th>
                <th>Status</th>
                <th>Applied On</th>
                <c:if test="${role == 'ADMIN'}"><th>Action</th></c:if>
            </tr>
            <c:forEach var="leave" items="${leaves}">
                <tr>
                    <c:if test="${role == 'ADMIN'}"><td>${leave.employeeName}</td></c:if>
                    <td>${leave.leaveType}</td>
                    <td>${leave.fromDate}</td>
                    <td>${leave.toDate}</td>
                    <td>${leave.reason}</td>
                    <td>
                        <span class="status status-${leave.status}">${leave.status}</span>
                    </td>
                    <td>${leave.appliedOn}</td>
                    <c:if test="${role == 'ADMIN'}">
                        <td>
                            <c:if test="${leave.status == 'PENDING'}">
                                <a class="btn btn-small" href="approveLeave?leaveId=${leave.leaveId}&status=APPROVED">Approve</a>
                                <a class="btn btn-small btn-danger" href="approveLeave?leaveId=${leave.leaveId}&status=REJECTED">Reject</a>
                            </c:if>
                            <c:if test="${leave.status != 'PENDING'}">
                                &mdash;
                            </c:if>
                        </td>
                    </c:if>
                </tr>
            </c:forEach>
        </table>
        </c:if>
    </div>
</body>
</html>
