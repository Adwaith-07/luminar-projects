<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<title>Flower Mart | Stock</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #fff8f5;
    color: #354b3c;
    margin: 0;
}

header {
    background: #355b45;
    color: white;
    padding: 22px 40px;
}

.container {
    padding: 40px 7%;
}

.box {
    background: white;
    padding: 25px;
    border-radius: 14px;
    margin-bottom: 25px;
    border: 1px solid #f3e5e1;
}

input {
    padding: 12px;
    margin: 8px;
    border: 1px solid #ddd;
    border-radius: 7px;
}

button {
    padding: 11px 20px;
    background: #355b45;
    color: white;
    border: none;
    border-radius: 7px;
    cursor: pointer;
}

table {
    width: 100%;
    border-collapse: collapse;
}

th, td {
    padding: 15px;
    text-align: left;
    border-bottom: 1px solid #eee;
}

th {
    background: #f6c8cf;
}
</style>
</head>

<body>

<header>
    <h1>🌸 Flower Mart | Stock Management</h1>
    <a href="/" style="color:white;">← Dashboard</a>
</header>

<div class="container">

    <h2>Stock Management</h2>
    <p>Monitor flower quantities in your shop.</p>

    <div class="box">

        <h3>➕ Add Stock Record</h3>

        <form action="/add-stock" method="post">

            <input type="number" name="flowerId"
                   placeholder="Flower ID" required>

            <input type="number" step="0.01" name="flowerQty"
                   placeholder="Quantity" required>

            <button type="submit">Add Stock</button>

        </form>

    </div>

    <div class="box">

        <h3>Available Stock Records</h3>

        <table>
            <tr>
                <th>Stock ID</th>
                <th>Flower ID</th>
                <th>Quantity</th>
                <th>Actions</th>
            </tr>

            <c:forEach var="stock" items="${stockList}">
                <tr>
                    <td>${stock.stockId}</td>
                    <td>${stock.flowerId}</td>
                    <td>${stock.flowerQty}</td>
                    <td>
    <a href="/edit-stock/${stock.stockId}">Edit</a>

    <form action="/delete-stock/${stock.stockId}"
          method="post"
          style="display:inline;"
          onsubmit="return confirm('Delete this stock record?');">

        <button type="submit" style="background:#c65353;">
            Delete
        </button>

    </form>
</td>
                </tr>
            </c:forEach>

        </table>

        <c:if test="${empty stockList}">
            <p>No stock records available.</p>
        </c:if>

    </div>

</div>

</body>
</html>