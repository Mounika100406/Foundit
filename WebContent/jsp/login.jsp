<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Campus Lost & Found - Login</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container">
    <h2>Login</h2>
    
    <form action="../login" method="post">
        <input type="email" name="email" placeholder="Email" required><br>
        <input type="password" name="password" placeholder="Password" required><br>
        <button type="submit">Login</button>
    </form>

    <p style="color:red;">
        ${error}
    </p>

    <div class="registration-section">
        <p>Don't have an account?</p>
        <button onclick="location.href='<%= request.getContextPath() %>/jsp/register.jsp'">
            Register
        </button>
    </div>
</div>
</body>
</html>