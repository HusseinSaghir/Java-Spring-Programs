<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Shopping Cart</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 900px;
            margin: 0 auto;
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            text-align: center;
        }
        .customer-info {
            background-color: #e8f5e9;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 20px;
            text-align: center;
        }
        .cart-items {
            margin: 20px 0;
        }
        .pizza-card {
            border: 1px solid #ddd;
            border-radius: 4px;
            padding: 15px;
            margin-bottom: 15px;
            background-color: #fafafa;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .pizza-info {
            flex: 1;
        }
        .delete-pizza {
            background-color: #f44336;
            color: white;
            padding: 8px 16px;
            text-decoration: none;
            border-radius: 4px;
        }
        .delete-pizza:hover {
            background-color: #da190b;
        }
        .delivery-form {
            background-color: #f9f9f9;
            padding: 20px;
            border-radius: 4px;
            margin-top: 20px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #555;
        }
        input[type="text"],
        select {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        .form-row {
            display: flex;
            gap: 15px;
        }
        .form-row .form-group {
            flex: 1;
        }
        .button-group {
            margin-top: 30px;
            text-align: center;
        }
        .btn {
            display: inline-block;
            padding: 12px 30px;
            text-decoration: none;
            border-radius: 4px;
            margin: 0 5px;
            border: none;
            cursor: pointer;
            font-size: 16px;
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
        .empty-cart {
            text-align: center;
            padding: 40px;
            color: #666;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Your Pizza Cart</h1>
        
        <div class="customer-info">
            <strong>Customer:</strong> ${customer.firstName} ${customer.lastName}
        </div>

        <c:if test="${empty cart}">
            <div class="empty-cart">
                <h2>Your cart is empty</h2>
                <p>Add some pizzas to get started!</p>
                <a href="${pageContext.request.contextPath}/orders/pizza/add?customerId=${customer.id}" class="btn btn-primary">Add Pizza</a>
            </div>
        </c:if>

        <c:if test="${not empty cart}">
            <div class="cart-items">
                <h2>Pizzas in Cart (${cart.size()})</h2>
                <c:forEach items="${cart}" var="pizza" varStatus="status">
                    <div class="pizza-card">
                        <div class="pizza-info">
                            <strong>Pizza #${status.index + 1}</strong><br>
                            <strong>Size:</strong> ${pizza.size}<br>
                            <strong>Toppings:</strong> 
                            <c:choose>
                                <c:when test="${empty pizza.toppings}">
                                    Plain (no toppings)
                                </c:when>
                                <c:otherwise>
                                    ${pizza.toppings}
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <a href="${pageContext.request.contextPath}/orders/cart/deletePizza/${status.index}?customerId=${customer.id}" 
                           class="delete-pizza"
                           onclick="return confirm('Remove this pizza from cart?')">Delete Pizza</a>
                    </div>
                </c:forEach>
            </div>

            <div class="delivery-form">
                <h3>Delivery Information</h3>
                <form method="POST" action="${pageContext.request.contextPath}/orders/placeOrder">
                    <input type="hidden" name="customerId" value="${customer.id}" />
                    
                    <div class="form-group">
                        <label>Street Address:</label>
                        <input type="text" name="deliveryAddress" required />
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label>City:</label>
                            <input type="text" name="deliveryCity" required />
                        </div>
                        <div class="form-group">
                            <label>State:</label>
                            <select name="deliveryState" required>
                                <option value="">-- Select State --</option>
                                <c:forEach items="${states}" var="state">
                                    <option value="${state}">${state}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group">
                            <label>Zip Code:</label>
                            <input type="text" name="deliveryZip" pattern="[0-9]{5}" placeholder="12345" required />
                        </div>
                    </div>

                    <div class="button-group">
                        <button type="submit" class="btn btn-primary">Place Order</button>
                        <a href="${pageContext.request.contextPath}/orders/pizza/add?customerId=${customer.id}" class="btn btn-secondary">Add More Pizzas</a>
                    </div>
                </form>
            </div>
        </c:if>
    </div>
</body>
</html>