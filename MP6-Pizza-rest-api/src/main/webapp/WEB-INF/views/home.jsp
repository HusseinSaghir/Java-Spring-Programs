<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pizza Order System</title>
</head>
<body>
    <h1>Pizza Order System - REST API</h1>
    
    <h2>Main Application</h2>
    <a href="${pageContext.request.contextPath}/pizza/order">Place Order</a> |
    <a href="${pageContext.request.contextPath}/pizza/customers">Manage Customers & Orders</a>
    
    <h2>REST API - Customers</h2>
    <a href="${pageContext.request.contextPath}/api/customers" target="_blank">Get All Customers</a>
    
    <h2>REST API - Orders</h2>
    <a href="${pageContext.request.contextPath}/api/orders" target="_blank">Get All Orders</a>
</body>
</html>