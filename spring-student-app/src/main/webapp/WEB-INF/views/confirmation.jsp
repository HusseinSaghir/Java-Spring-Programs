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
		Pet Name: ${pet.name} Species: ${pet.species } Gender: ${pet.gender}

		<c:forEach var="eachSource" items="${pet.sources }">
			<li>${eachSource }</li>
		</c:forEach>

	</p>



	<br />
	<a href="showForm">Enter Another Pet</a>
</body>
</html>