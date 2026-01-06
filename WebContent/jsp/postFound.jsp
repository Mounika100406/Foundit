<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Post Found Item</title>
<link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>Post Found Item</h2>

<form action="../postFound" method="post" enctype="multipart/form-data">

    <label>Item Name</label>
    <input type="text" name="itemName" required>

    <label>Category</label>
    <input type="text" name="category" required>

    <label>Location</label>
    <input type="text" name="location" required>

    <label>Description</label>
    <textarea name="description" rows="4" required></textarea>

    <label>Found Date</label>
    <input type="date" name="foundDate" required>

    <label>Upload Image</label>
    <input type="file" name="image" accept="image/*">

    <button type="submit">Submit Found Item</button>

</form>

</body>
</html>