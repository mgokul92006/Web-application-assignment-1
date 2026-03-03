<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Customer Feedback System</title>

<!-- Correct CSS Path -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style.css">

</head>
<body>

<div class="container">

    <h1>Customer Feedback System</h1>
    <br>

    <a href="${pageContext.request.contextPath}/addfeedback.jsp">
        Add Feedback
    </a>

    <br><br>

    <a href="${pageContext.request.contextPath}/ViewFeedbackServlet">
        View Feedback
    </a>

</div>

</body>
</html>