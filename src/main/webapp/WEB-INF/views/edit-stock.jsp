<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Edit Stock</title>
</head>
<body>

<h2>Edit Stock Record</h2>

<form action="/update-stock" method="post">

    <input type="hidden" name="stockId"
           value="${stock.stockId}">

    <label>Flower ID:</label>
    <input type="number" name="flowerId"
           value="${stock.flowerId}" required>

    <label>Quantity:</label>
    <input type="number" step="0.01" name="flowerQty"
           value="${stock.flowerQty}" required>

    <button type="submit">Update Stock</button>

</form>

<a href="/stock">Back to Stock</a>

</body>
</html>