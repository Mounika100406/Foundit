<%@ page import="java.util.List" %>
<%@ page import="model.LostItem" %>
<%@ page import="service.ItemService" %>
<%
    ItemService service = new ItemService();
    List<LostItem> lostItems = service.getAllLostItems();
%>
<html>
<head>
    <title>Lost Items</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container">
    <h2>Lost Items</h2>
    <table border="1">
        <tr>
            <th>Item Name</th>
            <th>Category</th>
            <th>Location</th>
            <th>Description</th>
            <th>Lost Date</th>
        </tr>
        <% for(LostItem item : lostItems) { %>
            <tr>
                <td><%= item.getItemName() %></td>
                <td><%= item.getCategory() %></td>
                <td><%= item.getLocation() %></td>
                <td><%= item.getDescription() %></td>
                <td><%= item.getLostDate() %></td>
            </tr>
        <% } %>
    </table>
</div>
</body>
</html>