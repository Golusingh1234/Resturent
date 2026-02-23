
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
HttpSession s = request.getSession(false);

if (s == null || s.getAttribute("adminUser") == null) {
	response.sendRedirect("adminlogin.jsp");
	return;
}
%>
<%
String admin = (String) session.getAttribute("adminUser");
if (admin == null) {
	response.sendRedirect("adminlogin.jsp");
	return;
}
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Admin Panel</title>
<link href="css/Adminstyle.css" rel="style.css">
<style>
/* Reset default styles */
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: Arial, sans-serif;
}
/* Header styles */
header {
	background-color: #333;
	color: #fff;
	padding: 10px;
}

header h1 {
	margin: 0;
}
/* Navigation styles */
nav {
	background-color: #f0f0f0;
	padding: 10px;
}

nav ul {
	list-style-type: none;
	margin: 0;
	padding: 0;
}

nav ul li {
	display: inline;
	margin-right: 10px;
}

nav ul li a {
	color: #333;
	text-decoration: none;
	padding: 5px 10px;
	border-radius: 5px;
}

nav ul li a:hover {
	background-color: #ddd;
	color: #333;
}
/* Main content styles */
.content {
	padding: 200px;
}
/* Footer styles */
footer {
	background-color: #333;
	color: #fff;
	padding: 10px;
	text-align: center;
}
</style>
</head>
<body>
	<header>
		<h1>Admin Panel</h1>
		<h2><%@include file="message.jsp"%></h2>
		<%
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		response.setDateHeader("Expires", 0);
		%>

	</header>
	<nav>
		<ul>
			<li><a href="#">Home</a></li>
			<li><a href="ReadMessageServlet">Read Message</a></li>
			<li><a href="AddService.jsp">Add Service</a></li>
			<li><a href="ReadDeleteUpdateModule">Read Service</a></li>
			<li><a href="LogoutServlet">Logout</a></li>

			<li><a href="#">Change Password</a></li>
		</ul>
	</nav>
	<div class="content">
		<h2>Welcome to the Admin Panel</h2>
		<p>This is the main content area where you can manage your admin
			tasks.</p>
	</div>
	<footer>
		<p>&copy; 2024 Admin Panel. All rights reserved.</p>
	</footer>
</body>
</html>

