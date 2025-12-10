<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Pizza Order Form</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }
        .form-container {
            width: 600px;
            margin: 0 auto;
        }
        h1 {
            text-align: center;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        input[type="text"],
        input[type="email"],
        select {
            width: 100%;
            padding: 8px;
            border: 1px solid #ddd;
            box-sizing: border-box;
        }
        .error {
            color: red;
            font-size: 12px;
        }
        .checkbox-group {
            margin-top: 10px;
        }
        input[type="checkbox"] {
            margin-right: 10px;
        }
        .checkbox-item {
            margin-bottom: 8px;
        }
        button {
            padding: 8px 16px;
            cursor: pointer;
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>Pizza Order Form</h1>
        
        <form:form method="POST" action="order" modelAttribute="pizza">
            
            <div class="form-group">
                <label>Name:</label>
                <form:input path="name" />
                <form:errors path="name" cssClass="error" />
            </div>

            <div class="form-group">
                <label>Street Address:</label>
                <form:input path="street" />
                <form:errors path="street" cssClass="error" />
            </div>

            <div class="form-group">
                <label>City:</label>
                <form:input path="city" />
                <form:errors path="city" cssClass="error" />
            </div>

            <div class="form-group">
                <label>State:</label>
                <form:select path="state">
                    <form:option value="">-- Select State --</form:option>
                    <form:options items="${states}" />
                </form:select>
                <form:errors path="state" cssClass="error" />
            </div>

            <div class="form-group">
                <label>Zip Code:</label>
                <form:input path="zip" placeholder="12345" />
                <form:errors path="zip" cssClass="error" />
            </div>

            <div class="form-group">
                <label>Pizza Size:</label>
                <form:select path="size">
                    <form:option value="">-- Select Size --</form:option>
                    <form:options items="${sizes}" />
                </form:select>
                <form:errors path="size" cssClass="error" />
            </div>

            <div class="form-group">
                <label>Toppings:</label>
                <div class="checkbox-group">
                    <c:forEach items="${toppings}" var="topping">
                        <div class="checkbox-item">
                            <form:checkbox path="toppings" value="${topping}" />
                            <label style="display: inline; font-weight: normal;">${topping}</label>
                        </div>
                    </c:forEach>
                </div>
            </div>

            <button type="submit">Submit Order</button>

        </form:form>
    </div>
</body>
</html>