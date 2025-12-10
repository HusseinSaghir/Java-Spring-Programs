<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmation</title>
<style>
    body {
        font-family: Arial, sans-serif;
        margin: 50px;
        background-color: #f9f9f9;
    }
    .container {
        max-width: 600px;
        margin: 0 auto;
        background-color: white;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    }
    h1 {
        color: #4CAF50;
        text-align: center;
    }
    .success-icon {
        text-align: center;
        font-size: 50px;
        color: #4CAF50;
        margin-bottom: 20px;
    }
    .order-details {
        background-color: #f5f5f5;
        padding: 20px;
        border-radius: 5px;
        margin: 20px 0;
    }
    .detail-row {
        padding: 8px 0;
        border-bottom: 1px solid #ddd;
    }
    .detail-row:last-child {
        border-bottom: none;
    }
    .label {
        font-weight: bold;
        color: #333;
        display: inline-block;
        width: 150px;
    }
    .value {
        color: #666;
    }
    .total {
        font-size: 20px;
        font-weight: bold;
        color: #d32f2f;
        text-align: right;
        margin-top: 20px;
        padding-top: 15px;
        border-top: 2px solid #d32f2f;
    }
    .button {
        display: inline-block;
        background-color: #4CAF50;
        color: white;
        padding: 12px 30px;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
        font-weight: bold;
        text-decoration: none;
        margin-top: 20px;
        text-align: center;
    }
    .button:hover {
        background-color: #45a049;
    }
    .button-secondary {
        background-color: #008CBA;
    }
    .button-secondary:hover {
        background-color: #007399;
    }
    .button-container {
        text-align: center;
        margin-top: 30px;
    }
</style>
</head>
<body>
    <div class="container">
        <div class="success-icon">✓</div>
        <h1>Order Confirmed!</h1>
        <p style="text-align: center; color: #666;">Thank you for your order. Your pizza is being prepared!</p>
        
        <div class="order-details">
            <h3>Customer Information</h3>
            <div class="detail-row">
                <span class="label">Name:</span>
                <span class="value">${customer.firstName} ${customer.lastName}</span>
            </div>
            <div class="detail-row">
                <span class="label">Email:</span>
                <span class="value">${customer.email}</span>
            </div>
            <div class="detail-row">
                <span class="label">Phone:</span>
                <span class="value">${customer.phone}</span>
            </div>
            <div class="detail-row">
                <span class="label">Delivery Address:</span>
                <span class="value">${customer.address}</span>
            </div>
        </div>
        
        <div class="order-details">
            <h3>Order Details</h3>
            <div class="detail-row">
                <span class="label">Order ID:</span>
                <span class="value">#${order.id}</span>
            </div>
            <div class="detail-row">
                <span class="label">Pizza Size:</span>
                <span class="value">${pizza.size}</span>
            </div>
            <div class="detail-row">
                <span class="label">Toppings:</span>
                <span class="value">${pizza.toppings}</span>
           </div>
        
        <div class="button-container">
            <a href="${pageContext.request.contextPath}/pizza/order" class="button">Place Another Order</a>
            <a href="${pageContext.request.contextPath}/pizza/home" class="button button-secondary">Back to Home</a>
        </div>
    </div>
</body>
</html>