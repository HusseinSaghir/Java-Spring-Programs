<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Confirmation</title>
</head>
<body>
	<h2>Pet Information</h2>
	<!-- Fixed: changed ${paramn.petName} to ${param.petName} -->
	<p>
		Customer Name: ${customer.name} <br>
		Customer Age: ${customer.age} <br>
		Customer Zipcode: ${customer.zipcode} <br>
		Favorite Course: ${customer.favoriteCourse }

		</p>

	



	<br />
	<a href="showForm">Enter Another Pet</a>
</body>
</html>