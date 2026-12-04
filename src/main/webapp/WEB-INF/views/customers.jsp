<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Flower Mart | Customers</title>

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

.form-box, .table-box {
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
    <h1>🌸 Flower Mart | Customers</h1>
    <a href="/" style="color:white;">← Dashboard</a>
</header>

<div class="container">

    <h2>Customer Management</h2>
    <p>Manage your valued customers.</p>

    <div class="form-box">
        <h3>➕ Add New Customer</h3>

        <form action="/add-customer" method="post">

            <input type="text" name="customerName"
                   placeholder="Customer Name" required>

            <input type="text" name="customerAddress"
                   placeholder="Address" required>

            <input type="text" name="customerMobile"
                   placeholder="Mobile Number" required>

            <button type="submit">Add Customer</button>

        </form>
    </div>

    <div class="table-box">

        <h3>Customer List</h3>

        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Address</th>
                <th>Mobile</th>
                <th>Actions</th>
            </tr>

            <c:forEach var="customer" items="${customers}">
                <tr>
                    <td>${customer.customerId}</td>
                    <td>${customer.customerName}</td>
                    <td>${customer.customerAddress}</td>
                    <td>${customer.customerMobile}</td>
                    
                    <td>
    <a href="/edit-customer/${customer.customerId}">Edit</a>

    <form action="/delete-customer/${customer.customerId}"
          method="post"
          style="display:inline;"
          onsubmit="return confirm('Delete this customer?');">

        <button type="submit" style="background:#c65353;">
            Delete
        </button>

    </form>
</td>
                </tr>
            </c:forEach>

        </table>

        <c:if test="${empty customers}">
            <p>No customers available.</p>
        </c:if>

    </div>

</div>

</body>
</html>