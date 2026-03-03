<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Feedback</title>

<!-- If Style.css is inside webapp -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style.css">

</head>
<body>

<h2>Add Customer Feedback</h2>

<form action="${pageContext.request.contextPath}/AddFeedbackServlet" method="post">

    Name:
    <input type="text" name="customername" required>
    <br><br>

    Email:
    <input type="email" name="email" required>
    <br><br>

    Rating:
    <input type="number" name="rating" min="1" max="5" required>
    <br><br>

    Comments:
    <br>
    <textarea name="comments" rows="4" cols="30" required></textarea>
    <br><br>

    <input type="submit" value="Submit Feedback">

</form>

<br>

<a href="${pageContext.request.contextPath}/index.jsp">Back to Home</a>

</body>
</html>