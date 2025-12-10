<!DOCTYPE html>
<html>
<head>
    <title>Pizza Ordering System - REST API</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 1200px;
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
        .section {
            margin: 30px 0;
            padding: 20px;
            background-color: #f9f9f9;
            border-radius: 4px;
        }
        h2 {
            color: #4CAF50;
            border-bottom: 2px solid #4CAF50;
            padding-bottom: 10px;
        }
        .api-item {
            margin: 15px 0;
            padding: 15px;
            background-color: white;
            border-left: 4px solid #2196F3;
        }
        .method {
            display: inline-block;
            padding: 4px 12px;
            border-radius: 4px;
            font-weight: bold;
            margin-right: 10px;
            color: white;
        }
        .get { background-color: #4CAF50; }
        .post { background-color: #FF9800; }
        .put { background-color: #2196F3; }
        .delete { background-color: #f44336; }
        .endpoint {
            font-family: 'Courier New', monospace;
            background-color: #f5f5f5;
            padding: 8px;
            border-radius: 4px;
            display: inline-block;
            margin: 5px 0;
        }
        .description {
            color: #666;
            margin-top: 5px;
        }
        .nav-button {
            display: inline-block;
            padding: 15px 30px;
            margin: 10px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            font-size: 16px;
        }
        .nav-button:hover {
            background-color: #45a049;
        }
        .nav-section {
            text-align: center;
            margin: 30px 0;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Pizza Ordering System - REST API Documentation</h1>
        
        <div class="nav-section">
            <a href="${pageContext.request.contextPath}/customers" class="nav-button">Go to Pizza Order System</a>
        </div>

        <!-- Customer APIs -->
        <div class="section">
            <h2>Customer API Endpoints</h2>
            
            <div class="api-item">
                <span class="method get">GET</span>
                <span class="endpoint">/api/customers</span>
                <div class="description">Get all customers</div>
            </div>

            <div class="api-item">
                <span class="method get">GET</span>
                <span class="endpoint">/api/customers/{id}</span>
                <div class="description">Get a specific customer by ID</div>
            </div>

            <div class="api-item">
                <span class="method post">POST</span>
                <span class="endpoint">/api/customers</span>
                <div class="description">Create a new customer</div>
            </div>

            <div class="api-item">
                <span class="method put">PUT</span>
                <span class="endpoint">/api/customers/{id}</span>
                <div class="description">Update an existing customer</div>
            </div>

            <div class="api-item">
                <span class="method delete">DELETE</span>
                <span class="endpoint">/api/customers/{id}</span>
                <div class="description">Delete a customer</div>
            </div>
        </div>

        <!-- Order APIs -->
        <div class="section">
            <h2>Order API Endpoints</h2>
            
            <div class="api-item">
                <span class="method get">GET</span>
                <span class="endpoint">/api/orders</span>
                <div class="description">Get all orders with customer and pizza information</div>
            </div>

            <div class="api-item">
                <span class="method get">GET</span>
                <span class="endpoint">/api/orders/{id}</span>
                <div class="description">Get a specific order by ID</div>
            </div>

            <div class="api-item">
                <span class="method post">POST</span>
                <span class="endpoint">/api/orders</span>
                <div class="description">Create a new order with multiple pizzas</div>
            </div>

            <div class="api-item">
                <span class="method delete">DELETE</span>
                <span class="endpoint">/api/orders/{id}</span>
                <div class="description">Delete an order</div>
            </div>
        </div>

        <!-- Example JSON -->
        <div class="section">
            <h2>Example JSON Formats</h2>
            
            <h3>Customer JSON (POST/PUT):</h3>
            <pre style="background-color: #f5f5f5; padding: 15px; border-radius: 4px; overflow-x: auto;">
{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phone": "(123) 456-7890"
}
            </pre>

            <h3>Order JSON (POST):</h3>
            <pre style="background-color: #f5f5f5; padding: 15px; border-radius: 4px; overflow-x: auto;">
{
    "customerId": 1,
    "deliveryAddress": "123 Main St",
    "deliveryCity": "Ann Arbor",
    "deliveryState": "Michigan",
    "deliveryZip": "48104",
    "pizzas": [
        {
            "size": "Large",
            "toppings": "Pepperoni,Mushrooms,Cheese"
        },
        {
            "size": "Medium",
            "toppings": "Sausage,Onions"
        }
    ]
}
            </pre>
        </div>

        <div class="nav-section">
            <p style="color: #666;">Use Postman or any REST client to test these endpoints</p>
            <p style="color: #666;">Base URL: <code>http://localhost:8080/pizza-ordering-system</code></p>
        </div>
    </div>
</body>
</html>