<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Employee Leave & Attendance System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="center-box">
        <h2>Employee Login</h2>

        <% if (request.getAttribute("message") != null) { %>
            <p class="message"><%= request.getAttribute("message") %></p>
        <% } %>

        <form action="login" method="post">
            <label>Email</label>
            <input type="email" name="email" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit" class="btn">Login</button>
        </form>

        <p>New here? <a href="register.jsp">Create an account</a></p>
    </div>
</body>
</html>
