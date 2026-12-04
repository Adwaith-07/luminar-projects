<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Flower Stock History</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #fff8f5;
            margin: 0;
            padding: 30px;
            color: #355b45;
        }

        h1 {
            text-align: center;
        }

        .container {
            max-width: 900px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 4px 15px #ddd;
        }

        input, button {
            padding: 11px;
            margin: 7px 3px;
            border: 1px solid #ddd;
            border-radius: 7px;
        }

        button {
            background: #355b45;
            color: white;
            cursor: pointer;
        }

        table {
            width: 100%;
            margin-top: 25px;
            border-collapse: collapse;
        }

        th, td {
            padding: 13px;
            border-bottom: 1px solid #eee;
            text-align: center;
        }

        th {
            background: #f6c8cf;
        }

        a {
            color: #355b45;
        }
    </style>
</head>
<body>

<div class="container">
    <h1>🌸 Flower Stock History</h1>

    <form action="/add-flower-stock-history" method="post">
        <input type="number" name="flowerId"
               placeholder="Flower ID" required>

        <input type="datetime-local" name="stockDate" required>

        <input type="number" step="0.01" name="stockPerDate"
               placeholder="Stock Quantity" required>

        <button type="submit">Add Stock History</button>
    </form>

    <table>
        <tr>
            <th>ID</th>
            <th>Flower ID</th>
            <th>Stock Date</th>
            <th>Stock Quantity</th>
        </tr>

        <c:forEach var="history" items="${historyList}">
            <tr>
                <td>${history.stockHistoryId}</td>
                <td>${history.flowerId}</td>
                <td>${history.stockDate}</td>
                <td>${history.stockPerDate}</td>
            </tr>
        </c:forEach>
    </table>

    <br>
    <a href="/">← Back to Dashboard</a>
</div>

</body>
</html>