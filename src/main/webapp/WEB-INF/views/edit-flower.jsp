<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Flower | Flower Mart</title>
</head>
<body>

    <h2>Edit Flower 🌸</h2>

    <form action="/update-flower" method="post">

        <input type="hidden" name="flowerId"
               value="${flower.flowerId}">

        <label>Flower Name:</label>

        <input type="text" name="flowerName"
               value="${flower.flowerName}" required>

        <button type="submit">Update Flower</button>

    </form>

    <a href="/flowers">Back to Flowers</a>

</body>
</html>