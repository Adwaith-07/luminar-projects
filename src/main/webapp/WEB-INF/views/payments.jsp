<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Flower Mart | Payments</title>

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

input, select {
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
    <h1>🌸 Flower Mart | Payments</h1>
    <a href="/" style="color:white;">← Dashboard</a>
</header>

<div class="container">

    <h2>Payment Management</h2>
    <p>Track customer payments and payment methods.</p>

    <div class="box">

        <h3>➕ Add Payment</h3>

        <form action="/add-payment" method="post">

            <input type="number" name="saleId"
                   placeholder="Sale ID" required>

            <input type="datetime-local" name="paymentDate" required>

            <select name="paymentMode" required>
                <option value="">Select Payment Mode</option>
                <option value="Cash">Cash</option>
                <option value="UPI">UPI</option>
                <option value="Card">Card</option>
                <option value="Bank Transfer">Bank Transfer</option>
            </select>

            <button type="submit">Save Payment</button>

        </form>

    </div>

    <div class="box">

        <h3>Payment Records</h3>

        <table>
            <tr>
                <th>Payment ID</th>
                <th>Sale ID</th>
                <th>Payment Date</th>
                <th>Payment Mode</th>
            </tr>

            <c:forEach var="payment" items="${paymentList}">
                <tr>
                    <td>${payment.paymentId}</td>
                    <td>${payment.saleId}</td>
                    <td>${payment.paymentDate}</td>
                    <td>${payment.paymentMode}</td>
                </tr>
            </c:forEach>

        </table>

        <c:if test="${empty paymentList}">
            <p>No payment records available.</p>
        </c:if>

    </div>

</div>

</body>
</html>