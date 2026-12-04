<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Flower Mart Dashboard</title>

<style>
.navbar {
    background-color: #f8dce5;
    padding: 15px 25px;
    display: flex;
    gap: 25px;
    flex-wrap: wrap;
}

.navbar a {
    text-decoration: none;
    color: #9c3658;
    font-weight: bold;
}

.navbar a:hover {
    color: #d96c8c;
}
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background-color: #fff7f8;
        color: #444;
    }

    .header {
        background-color: #d96c8c;
        color: white;
        padding: 22px 30px;
    }

    .header h1 {
        margin: 0;
    }

    .container {
        padding: 30px;
    }

    .welcome {
        margin-bottom: 25px;
    }

    .cards {
        display: flex;
        gap: 20px;
        flex-wrap: wrap;
    }

    .card {
        background: white;
        padding: 25px;
        border-radius: 12px;
        width: 200px;
        box-shadow: 0 3px 10px #00000012;
    }

    .card h3 {
        color: #d96c8c;
        margin-top: 0;
    }

    .card p {
        font-size: 28px;
        font-weight: bold;
        margin-bottom: 0;
    }
</style>
</head>

<body>

<div class="header">
    <h1>🌸 Flower Mart</h1>
    <p>Admin Dashboard</p>
</div>
<div class="navbar">
    <a href="/flowers">Flowers</a>
    <a href="/customers">Customers</a>
    <a href="/stock">Stock</a>
    <a href="/sales">Sales</a>
    <a href="/payments">Payments</a>
    <a href="/flower-rate-history">Flower Rate History</a>
    <a href="/flower-stock-history">Stock History</a>
</div>
<div class="container">

    <div class="welcome">
        <h2>Welcome, Admin!</h2>
        <p>Manage your flower shop from one place.</p>
    </div>

    <div class="cards">

        <div class="card">
            <h3>Total Flowers</h3>
           <h2>${totalFlowers }</h2>
        </div>

        <div class="card">
            <h3>Customers</h3>
           <h2>${totalCustomers }</h2>
        </div>

        <div class="card">
            <h3>Stock Records</h3>
 <h2>${totalStockRecords }</h2>
         </div>

        <div class="card">
            <h3>Total Sales</h3>
            <h2>${totalSales }</h2>
        </div>

    </div>

</div>

</body>
</html>