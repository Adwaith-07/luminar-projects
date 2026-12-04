<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Edit Customer</title>
</head>
<body>

<h2>Edit Customer</h2>

<form action="/update-customer" method="post">

    <input type="hidden" name="customerId"
           value="${customer.customerId}">

    <input type="text" name="customerName"
           value="${customer.customerName}" required>

    <input type="text" name="customerAddress"
           value="${customer.customerAddress}" required>

    <input type="text" name="customerMobile"
           value="${customer.customerMobile}" required>

    <button type="submit">Update Customer</button>

</form>

<a href="/customers">Back</a>

</body>
</html>