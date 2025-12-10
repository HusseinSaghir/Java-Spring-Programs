<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer Orders</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            text-align: center;
        }
        .customer-info {
            background-color: #f9f9f9;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 20px;
            border-left: 4px solid #4CAF50;
        }
        .button-group {
            margin-bottom: 20px;
        }
        .btn {
            display: inline-block;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            margin-right: 10px;
        }
        .btn-primary {
            background-color: #4CAF50;
            color: white;
        }
        .btn-primary:hover {
            background-color: #45a049;
        }
        .btn-secondary {
            background-color: #2196F3;
            color: white;
        }
        .btn-secondary:hover {
            background-color: #0b7dda;
        }
        .order-card {
            border: 1px solid #ddd;
            border-radius: 4px;
            padding: 15px;
            margin-bottom: 15px;
            background-color: #fafafa;
        }
        .order-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 10px;
            border-bottom: 2px solid #4CAF50;
            padding-bottom: 10px;
        }
        .order-info {
            flex: 1;
        }
        .order-actions {
            text-align: right;
        }
        .pizza-list {
            margin: 10px 0;
        }
        .pizza-item {
            background-color: white;
            padding: 10px;
            margin: 5px 0;
            border-left: 3px solid #FF9800;
        }
        .delete-btn {
            background-color: #f44336;
            color: white;
            padding: 8px 16px;
            text-decoration: none;
            border-radius: 4px;
        }
        .delete-btn:hover {
            background-color: #da190b;
        }
        .no-orders {
            text-align: center;
            padding: 40px;
            color: #666;
        }
     
    </style>
</head>
<body>
    <div class="container">
        <h1>🍕 Orders for ${customer.firstName} ${customer.lastName}</h1>
        
        <div class="customer-info">
            <strong>Email:</strong> ${customer.email} | 
            <strong>Phone:</strong> ${customer.phone} | 
            <strong>Address:</strong> ${customer.address}
        </div>

        <div class="button-group">
            <a href="${pageContext.request.contextPath}/pizza/order" class="btn btn-primary">Place New Order</a>
            <a href="${pageContext.request.contextPath}/pizza/customers" class="btn btn-secondary">Back to Customer List</a>
        </div>

        <c:if test="${empty orders}">
            <div class="no-orders">
                <h2>No orders yet</h2>
                <p>This customer hasn't placed any orders yet.</p>
            </div>
        </c:if>

        <c:if test="${not empty orders}">
            <h2>Order History (${orders.size()} orders)</h2>
            <c:forEach items="${orders}" var="order">
                <div class="order-card">
                    <div class="order-header">
                        <div class="order-info">
                            <strong>Order #${order.id}</strong><br>
                            <small>Date: <fmt:formatDate value="${order.orderDate}" pattern="MM/dd/yyyy HH:mm" /></small>
                        </div>
                        <div class="order-actions">
                            <a href="${pageContext.request.contextPath}/pizza/order/delete/${order.id}?customerId=${customer.id}" 
                               class="delete-btn"
                               onclick="return confirm('Are you sure you want to delete this order?')">Delete Order</a>
                        </div>
                    </div>
                    
                    <div class="pizza-list">
                        <strong>Pizzas in this order:</strong>
                        <c:forEach items="${order.pizzas}" var="pizza">
                            <div class="pizza-item">
                                <strong>Size:</strong> ${pizza.size} | 
                                <strong>Toppings:</strong> ${pizza.toppings} | 
                       
                            </div>
                        </c:forEach>
                    </div>
                    
                   
                </div>
            </c:forEach>
        </c:if>
    </div>
</body>
</html>