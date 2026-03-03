<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.feedback.model.Feedback" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Feedbacks</title>

<!-- Correct CSS path -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style.css">

</head>
<body>

<h2>Customer Feedback List</h2>

<table border="1" cellpadding="5">
<tr>
<th>Id</th>
<th>Name</th>
<th>Email</th>
<th>Rating</th>
<th>Comments</th>
<th>Action</th>
</tr>

<%
List<Feedback> list = (List<Feedback>) request.getAttribute("feedbackList");

if(list != null && !list.isEmpty()) {
    for(Feedback f : list) {
%>

<tr>
<td><%= f.getFeedbackid() %></td>
<td><%= f.getCustomername() %></td>
<td><%= f.getEmail() %></td>
<td><%= f.getRating() %></td>
<td><%= f.getComments() %></td>
<td>
<a href="${pageContext.request.contextPath}/UpdateFeedbackServlet?id=<%= f.getFeedbackid() %>">Edit</a>
|
<a href="${pageContext.request.contextPath}/DeleteFeedbackServlet?id=<%= f.getFeedbackid() %>">Delete</a>
</td>
</tr>

<%
    }
} else {
%>

<tr>
<td colspan="6">No feedback records found</td>
</tr>

<%
}
%>

</table>

<br>

<!-- Corrected Back Link -->
<a href="${pageContext.request.contextPath}/index.jsp">Back to Home</a>

</body>
</html>