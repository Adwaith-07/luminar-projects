<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Flower Rate History</title>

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
    <h1>🌸 Flower Rate History</h1>
    <a href="/" style="color:white;">← Dashboard</a>
</header>

<div class="container">

    <h2>Flower Price Tracking</h2>
    <p>Maintain historical flower prices.</p>

    <div class="box">
        <h3>➕ Add Flower Rate</h3>

        <form action="/add-flower-rate" method="post">

            <input type="number" name="flowerId"
                   placeholder="Flower ID" required>

            <input type="datetime-local" name="dateFlowerRate"
                   required>

            <input type="number" step="0.01" name="flowerRate"
                   placeholder="Flower Rate" required>

            <button type="submit">Save Rate</button>

        </form>
    </div>

    <div class="box">
        <h3>Rate History Records</h3>

        <table>
            <tr>
                <th>Rate ID</th>
                <th>Flower ID</th>
                <th>Date</th>
                <th>Rate</th>
            </tr>

            <c:forEach var="history" items="${historyList}">
                <tr>
                    <td>${history.flowerRateId}</td>
                    <td>${history.flowerId}</td>
                    <td>${history.dateFlowerRate}</td>
                    <td>₹ ${history.flowerRate}</td>
                </tr>
            </c:forEach>

        </table>

        <c:if test="${empty historyList}">
            <p>No rate history available.</p>
        </c:if>
    </div>

</div>

</body>
</html>