
<%@page import="com.res.model.ContactPojo"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
HttpSession s = request.getSession(false);

if (s == null || s.getAttribute("adminUser") == null) {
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
		<h1>ReadContact Panel</h1>
		<h2><%@ include file="message.jsp"%></h2>
	</header>

	<nav>
		<ul>
			<li><a href="admin.jsp">Home</a></li>
			<li><a href="ReadMessageServlet">Refresh</a></li>
		</ul>

		<%
		ArrayList<ContactPojo> arrayList = (ArrayList<ContactPojo>) session.getAttribute("contactdata");

		if (arrayList != null && !arrayList.isEmpty()) {
			for (ContactPojo cp : arrayList) {
		%>

		<div class="contact-card">
			<p>
				<b>Name:</b>
				<%=cp.getName()%></p>
			<p>
				<b>Email:</b>
				<%=cp.getEmail()%></p>
			<p>
				<b>Subject:</b>
				<%=cp.getSubject()%></p>
			<p>
				<b>Message:</b>
				<%=cp.getMessage()%></p>
			<p>
				<b>Created at:</b>
				<%=cp.getCreated_at()%></p>

			<form action="DeleteContactServlet" method="post">
				<input type="hidden" name="customer_id"
					value="<%=cp.getCustomer_id()%>">
				<button type="submit">Delete</button>
			</form>
		</div>

		<%
		} // end for
		} else {
		%>
		<p>No contact messages found.</p>
		<%
		}
		%>

	</nav>

</body>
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

