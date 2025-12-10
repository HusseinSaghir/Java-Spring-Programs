<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Pizza to Order</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 700px;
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
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #555;
        }
        select {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
            font-size: 14px;
        }
        .checkbox-group {
            margin-top: 10px;
        }
        .checkbox-item {
            margin-bottom: 10px;
            padding: 8px;
            background-color: #f9f9f9;
            border-radius: 4px;
        }
        input[type="checkbox"] {
            margin-right: 10px;
        }
        .checkbox-item label {
            display: inline;
            font-weight: normal;
        }
        .button-group {
            margin-top: 30px;
            text-align: center;
        }
        button {
            padding: 12px 30px;
            background-color: #FF9800;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
        }
        button:hover {
            background-color: #F57C00;
        }
        .cancel-link {
            display: inline-block;
            margin-left: 10px;
            padding: 12px 30px;
            background-color: #999;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }
        .cancel-link:hover {
            background-color: #888;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Add Pizza to Order</h1>
        
        <div class="customer-info">
            <strong>Customer:</strong> ${customer.firstName} ${customer.lastName}
        </div>

        <form:form method="POST" action="${pageContext.request.contextPath}/orders/pizza/addToCart" modelAttribute="pizza">
            <input type="hidden" name="customerId" value="${customer.id}" />
            
            <div class="form-group">
                <label>Pizza Size:</label>
                <form:select path="size">
                    <form:option value="">-- Select Size --</form:option>
                    <form:options items="${sizes}" />
                </form:select>
            </div>

            <div class="form-group">
                <label>Select Toppings:</label>
                <div class="checkbox-group">
                    <c:forEach items="${toppings}" var="topping">
                        <div class="checkbox-item">
                            <input type="checkbox" name="toppings" value="${topping}" id="topping_${topping}" />
                            <label for="topping_${topping}">${topping}</label>
                        </div>
                    </c:forEach>
                </div>
            </div>

            <div class="button-group">
                <button type="submit">Add Pizza to Cart</button>
                <a href="${pageContext.request.contextPath}/orders/customer/${customer.id}" class="cancel-link">Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>