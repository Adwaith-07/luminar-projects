<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Flower Mart | Sales</title>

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
    <h1>🌸 Flower Mart | Sales</h1>
    <a href="/" style="color:white;">← Dashboard</a>
</header>

<div class="container">

    <h2>Sales Management</h2>
    <p>Manage your flower shop sales and bills.</p>

    <div class="box">
        <h3>➕ Add New Sale</h3>

        <form action="/add-sale" method="post">

            <input type="number" name="customerId"
                   placeholder="Customer ID" required>

            <input type="number" name="billNo"
                   placeholder="Bill Number" required>

            <input type="datetime-local" name="saleDate" required>

            <input type="number" step="0.01" name="saleTotalAmt"
                   placeholder="Total Amount" required>

            <button type="submit">Add Sale</button>

        </form>
    </div>

    <div class="box">
        <h3>Sales Records</h3>

        <table>
            <tr>
                <th>Sale ID</th>
                <th>Customer ID</th>
                <th>Bill Number</th>
                <th>Sale Date</th>
                <th>Total Amount</th>
            </tr>

            <c:forEach var="sale" items="${salesList}">
                <tr>
                    <td>${sale.saleId}</td>
                    <td>${sale.customerId}</td>
                    <td>${sale.billNo}</td>
                    <td>${sale.saleDate}</td>
                    <td>₹ ${sale.saleTotalAmt}</td>
                </tr>
            </c:forEach>
        </table>

        <c:if test="${empty salesList}">
            <p>No sales records available.</p>
        </c:if>
    </div>

</div>

</body>
</html>