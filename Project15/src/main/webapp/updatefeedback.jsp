<%@ page import="com.feedback.model.Feedback" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<%
    Feedback f = (Feedback) request.getAttribute("feedback");
%>

<!DOCTYPE html>
<html>
<head>
<title>Update Feedback</title>

<!-- Correct CSS path -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style.css">

</head>
<body>

<h2>Update Feedback</h2>

<form action="${pageContext.request.contextPath}/UpdateFeedbackServlet" method="post">

    <!-- VERY IMPORTANT: Hidden ID Field -->
    <input type="hidden" name="feedbackid" value="<%=f.getFeedbackid()%>">

    Name:
    <input type="text" name="customername"
           value="<%=f.getCustomername()%>" required>
    <br><br>

    Email:
    <input type="email" name="email"
           value="<%=f.getEmail()%>" required>
    <br><br>

    Rating (1-5):
    <input type="number" name="rating" min="1" max="5"
           value="<%=f.getRating()%>" required>
    <br><br>

    Comments:
    <br>
    <textarea name="comments" rows="4" cols="30" required>
<%=f.getComments()%></textarea>
    <br><br>

    <input type="submit" value="Update">

</form>

<br>

<a href="${pageContext.request.contextPath}/ViewFeedbackServlet">
    Cancel
</a>

</body>
</html>