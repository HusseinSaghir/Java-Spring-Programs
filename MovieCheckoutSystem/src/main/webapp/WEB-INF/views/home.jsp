<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Movie Checkout System</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 1200px;
            margin: 20px auto;
            padding: 0 20px;
            background: #f5f5f5;
        }
        
        h1 {
            color: #333;
            border-bottom: 2px solid #333;
            padding-bottom: 10px;
        }
        
        h2 {
            color: #555;
            margin-top: 30px;
        }
        
        .customer-section {
            background: white;
            padding: 15px;
            margin-bottom: 20px;
            border: 1px solid #ddd;
        }
        
        .customer-section form {
            display: inline-block;
            margin-left: 20px;
        }
        
        .form-section {
            background: white;
            padding: 20px;
            margin-bottom: 20px;
            border: 1px solid #ddd;
        }
        
        input, select {
            padding: 8px;
            margin: 5px;
            border: 1px solid #ccc;
        }
        
        button {
            padding: 8px 16px;
            margin: 5px;
            background: #333;
            color: white;
            border: none;
            cursor: pointer;
        }
        
        button:hover {
            background: #555;
        }
        
        table {
            width: 100%;
            background: white;
            border-collapse: collapse;
            margin-top: 10px;
        }
        
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        
        th {
            background: #f0f0f0;
        }
        
        a {
            color: #333;
            text-decoration: none;
            font-weight: bold;
        }
        
        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <h1>Movie Checkout System</h1>
    
    <div class="customer-section">
        <strong>Current User:</strong> ${currentCustomer.firstName} ${currentCustomer.lastName}
        
        <form action="${pageContext.request.contextPath}/movie/switchCustomer" method="post">
            <select name="customerId">
                <c:forEach items="${customers}" var="customer">
                    <option value="${customer.id}" ${customer.id == currentCustomer.id ? 'selected' : ''}>
                        ${customer.firstName} ${customer.lastName}
                    </option>
                </c:forEach>
            </select>
            <button type="submit">Switch</button>
        </form>
        
        <a href="${pageContext.request.contextPath}/movie/history" style="margin-left: 20px;">View History</a>
    </div>
    
    <div class="form-section">
        <h2>Add New Movie</h2>
        <form action="${pageContext.request.contextPath}/movie/addMovie" method="post">
            <div>
                <input type="text" name="title" placeholder="Title" required style="width: 300px;"/>
                <input type="number" name="releaseYear" placeholder="Release Year" required/>
                <input type="number" name="totalCopies" placeholder="Total Copies" required/>
            </div>
            <div style="margin: 10px 0;">
                <strong>Genre:</strong>
                <label><input type="checkbox" name="genre" value="Action"/> Action</label>
                <label><input type="checkbox" name="genre" value="Animation"/> Animation</label>
                <label><input type="checkbox" name="genre" value="Comedy"/> Comedy</label>
                <label><input type="checkbox" name="genre" value="Drama"/> Drama</label>
                <label><input type="checkbox" name="genre" value="Documentary"/> Documentary</label>
                <label><input type="checkbox" name="genre" value="Family"/> Family</label>
                <label><input type="checkbox" name="genre" value="Fantasy"/> Fantasy</label>
                <label><input type="checkbox" name="genre" value="Horror"/> Horror</label>
                <label><input type="checkbox" name="genre" value="Mystery"/> Mystery</label>
                <label><input type="checkbox" name="genre" value="Romance"/> Romance</label>
                <label><input type="checkbox" name="genre" value="Sci-Fi"/> Sci-Fi</label>
                <label><input type="checkbox" name="genre" value="Thriller"/> Thriller</label>
            </div>
            <div>
                <input type="text" name="description" placeholder="Description" required style="width: 500px;"/>
                <button type="submit">Add Movie</button>
            </div>
        </form>
    </div>
    
    <div class="form-section">
        <h2>Search Movies</h2>
        <form action="${pageContext.request.contextPath}/movie/search" method="get">
            <input type="text" name="keyword" placeholder="Search by title or description" value="${searchKeyword}"/>
            <button type="submit">Search</button>
            <a href="${pageContext.request.contextPath}/movie/home"><button type="button">Show All</button></a>
        </form>
    </div>
    
    <h2>Movies</h2>
    <table>
        <thead>
            <tr>
                <th>Title</th>
                <th>Genre</th>
                <th>Year</th>
                <th>Description</th>
                <th>Available</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${movies}" var="movie">
                <tr>
                    <td><strong>${movie.title}</strong></td>
                    <td>${movie.genre}</td>
                    <td>${movie.releaseYear}</td>
                    <td>${movie.description}</td>
                    <td>${movie.availableCopies} / ${movie.totalCopies}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/movie/checkout" method="post" style="display: inline;">
                            <input type="hidden" name="movieId" value="${movie.id}">
                            <button type="submit" ${movie.availableCopies <= 0 ? 'disabled' : ''}>Checkout</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/movie/return" method="post" style="display: inline;">
                            <input type="hidden" name="movieId" value="${movie.id}">
                            <button type="submit">Return</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>