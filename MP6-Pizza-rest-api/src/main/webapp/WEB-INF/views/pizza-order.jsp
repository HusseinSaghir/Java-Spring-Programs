<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pizza Order Form</title>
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
    .form-group {
        margin-bottom: 20px;
    }
    label {
        display: block;
        margin-bottom: 5px;
        font-weight: bold;
        color: #333;
    }
    input[type="text"],
    input[type="email"],
    input[type="tel"],
    textarea,
    select {
        width: 100%;
        padding: 10px;
        border: 1px solid #ddd;
        border-radius: 5px;
        box-sizing: border-box;
        font-size: 14px;
    }
    .checkbox-group {
        margin-left: 10px;
    }
    .checkbox-group label {
        display: inline-block;
        font-weight: normal;
        margin-right: 15px;
    }
    input[type="checkbox"] {
        margin-right: 5px;
    }
    .button {
        background-color: #4CAF50;
        color: white;
        padding: 12px 30px;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
        font-weight: bold;
        width: 100%;
        margin-top: 10px;
    }
    .button:hover {
        background-color: #45a049;
    }
    .back-link {
        display: block;
        text-align: center;
        margin-top: 20px;
        color: #4CAF50;
        text-decoration: none;
    }
    .back-link:hover {
        text-decoration: underline;
    }
</style>
</head>
<body>
    <div class="container">
        <h1>Pizza Order Form</h1>
        
        <form action="${pageContext.request.contextPath}/pizza/processOrder" method="post">
            
            <div class="form-group">
                <label for="firstName">First Name:</label>
                <input type="text" id="firstName" name="firstName" required>
            </div>
            
            <div class="form-group">
                <label for="lastName">Last Name:</label>
                <input type="text" id="lastName" name="lastName" required>
            </div>
            
            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" required>
            </div>
            
            <div class="form-group">
                <label for="phone">Phone:</label>
                <input type="tel" id="phone" name="phone" required>
            </div>
            
            <div class="form-group">
                <label for="address">Delivery Address:</label>
                <textarea id="address" name="address" rows="3" required></textarea>
            </div>
            
            <div class="form-group">
                <label for="size">Pizza Size:</label>
                <select id="size" name="size" required>
                    <option value="">-- Select Size --</option>
                    <option value="Small">Small</option>
                    <option value="Medium">Medium</option>
                    <option value="Large">Large</option>
                    <option value="Extra Large">Extra Large</option>
                </select>
            </div>
            
            <div class="form-group">
                <label>Toppings:</label>
                <div class="checkbox-group">
                    <label><input type="checkbox" name="toppings" value="Pepperoni"> Pepperoni</label><br>
                    <label><input type="checkbox" name="toppings" value="Sausage"> Sausage</label><br>
                    <label><input type="checkbox" name="toppings" value="Mushrooms"> Mushrooms</label><br>
                    <label><input type="checkbox" name="toppings" value="Onions"> Onions</label><br>
                    <label><input type="checkbox" name="toppings" value="Green Peppers"> Green Peppers</label><br>
                    <label><input type="checkbox" name="toppings" value="Black Olives"> Black Olives</label><br>
                    <label><input type="checkbox" name="toppings" value="Extra Cheese"> Extra Cheese</label><br>
                </div>
            </div>
            
            <button type="submit" class="button">Place Order</button>
        </form>
        
        <a href="${pageContext.request.contextPath}/pizza/home" class="back-link">Back to Home</a>
    </div>
</body>
</html>