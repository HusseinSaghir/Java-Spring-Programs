<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Order Confirmation</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }
        .confirmation-container {
            width: 600px;
            margin: 0 auto;
        }
        h1 {
            text-align: center;
        }
        .confirmation-content {
            margin: 20px 0;
        }
        .info-row {
            margin-bottom: 15px;
            border-bottom: 1px solid #ddd;
            padding-bottom: 10px;
        }
        .label {
            font-weight: bold;
            display: inline-block;
            width: 150px;
        }
        .value {
            display: inline-block;
        }
        .toppings-list {
            margin-top: 10px;
        }
        .back-link {
            text-align: center;
            margin-top: 20px;
        }
        a {
            padding: 8px 16px;
            text-decoration: underline;
            color: blue;
            cursor: pointer;
        }
    </style>
</head>
<body>
    <div class="confirmation-container">
        <h1>Order Confirmation</h1>
        
        <div class="confirmation-content">
            
            <div class="info-row">
                <span class="label">Name:</span>
                <span class="value">${pizza.name}</span>
            </div>

            <div class="info-row">
                <span class="label">Street:</span>
                <span class="value">${pizza.street}</span>
            </div>

            <div class="info-row">
                <span class="label">City:</span>
                <span class="value">${pizza.city}</span>
            </div>

            <div class="info-row">
                <span class="label">State:</span>
                <span class="value">${pizza.state}</span>
            </div>

            <div class="info-row">
                <span class="label">Zip Code:</span>
                <span class="value">${pizza.zip}</span>
            </div>

            <div class="info-row">
                <span class="label">Pizza Size:</span>
                <span class="value">${pizza.size}</span>
            </div>

            <div class="info-row">
                <span class="label">Toppings:</span>
                <div class="toppings-list">
                    <c:if test="${not empty pizza.toppings}">
                        <ul>
                            <c:forEach items="${pizza.toppings}" var="topping">
                                <li>${topping}</li>
                            </c:forEach>
                        </ul>
                    </c:if>
                    <c:if test="${empty pizza.toppings}">
                        <p>No toppings selected</p>
                    </c:if>
                </div>
            </div>

        </div>

        <div class="back-link">
            <a href="${pageContext.request.contextPath}/">Place Another Order</a>
        </div>

    </div>
</body>
</html>