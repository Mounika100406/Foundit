<%@ page import="java.util.List" %>
<%@ page import="model.FoundItem" %>
<%@ page import="service.ItemService" %>
<%
    ItemService service = new ItemService();
    List<FoundItem> foundItems = service.getAllFoundItems();
%>
<html>
<head>
    <title>Found Items</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container">
    <h2>Found Items</h2>
    <table border="1">
        <tr>
            <th>Item Name</th>
            <th>Category</th>
            <th>Location</th>
            <th>Description</th>
            <th>Found Date</th>
        </tr>
        <% for(FoundItem item : foundItems) { %>
            <tr>
                <td><%= item.getItemName() %></td>
                <td><%= item.getCategory() %></td>
                <td><%= item.getLocation() %></td>
                <td><%= item.getDescription() %></td>
                <td><%= item.getFoundDate() %></td>
            </tr>
        <% } %>
    </table>
</div>
</body>
</html>