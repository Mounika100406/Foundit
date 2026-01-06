<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null) {
        response.sendRedirect("login.jsp");
    }
%>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container">
    <h2>Welcome, <%= user.getName() %></h2>
    <ul>
        <li><a href="postLost.jsp">Report Lost Item</a></li>
        <li><a href="postFound.jsp">Report Found Item</a></li>
        <li><a href="viewLost.jsp">View Lost Items</a></li>
        <li><a href="viewFound.jsp">View Found Items</a></li>
        <li><a href="../logout">Logout</a></li>
    </ul>
</div>
</body>
</html>