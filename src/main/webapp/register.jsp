<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Employee Leave & Attendance System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="center-box">
        <h2>Employee Registration</h2>

        <% if (request.getAttribute("message") != null) { %>
            <p class="message"><%= request.getAttribute("message") %></p>
        <% } %>

        <form action="register" method="post">
            <label>Full Name</label>
            <input type="text" name="name" required>

            <label>Email</label>
            <input type="email" name="email" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <label>Department</label>
            <input type="text" name="department" placeholder="e.g. IT, HR, Finance" required>

            <button type="submit" class="btn">Register</button>
        </form>

        <p>Already have an account? <a href="login.jsp">Login here</a></p>
    </div>
</body>
</html>
