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

<-this is from table css code->

body {
    font-family: 'Segoe UI', Tahoma, sans-serif;
    background: linear-gradient(135deg, #667eea, #764ba2);
    height: 100vh;
    display: inline-block;
    align-items: center;
    justify-content: center;
    margin: 100px;
}

.service-form {
    background: #ffffff;
    padding: 50px;
    width: 350px;
    border-radius: 12px;
    box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
}

.service-form h2 {
    text-align: center;
    margin-bottom: 20px;
    color: #333;
}

.service-form input {
    width: 100%;
    padding: 12px;
    margin-bottom: 15px;
    border: 3px solid #ddd;
    border-radius: 8px;
    font-size: 14px;
    transition: 0.3s;
}

.service-form input:focus {
    border-color: #667eea;
    box-shadow: 0 0 5px rgba(102, 126, 234, 0.5);
    outline: none;
}

.service-form button {
    width: 100%;
    padding: 12px;
    background: linear-gradient(135deg, #667eea, #764ba2);
    border: none;
    border-radius: 8px;
    color: #fff;
    font-size: 16px;
    cursor: pointer;
    transition: 0.5s;
    justify-content: center;
}

.service-form button:hover {
    transform: translateY(-2px);
    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
}


</style>
</head>
<body>
	<header>
		<h1>AddService</h1>
		<h2><%@ include file="message.jsp"%></h2>
	</header>

	<nav>
		<ul>
			<li><a href="admin.jsp">Home</a></li>
			<!-- <li><a href="ReadDeleteUpdateModule">Refresh</a></li> -->
		</ul>
		<!--      <form action="ServiceModuleServlet1" method="post">
         <input type="text" name="iconname" placeholder="Enter Icon Name"><br>
         <input type="text" name="title" placeholder="Enter title"><br>
         <input type="text" name="description" placeholder="Enter Description "><br>
         <button>AddService</button> -->
	
	   <form action="ServiceModuleServlet1" method="post">
        <div class="input-group">
            <input type="text" id="iconname" name="iconname" placeholder="Enter Icon Name" oninput="updateCounter('iconname')"><br>
            <span id="iconname-counter" class="counter">0 characters</span>
            <span id="iconname-counter" class="counter">[5 to 30 characters]</span>
        </div>
        <div class="input-group">
            <input type="text" id="title" name="title" placeholder="Enter Title" oninput="updateCounter('title')"><br>
            <span id="title-counter" class="counter">0 characters</span>
             <span id="iconname-counter" class="counter">[5 to 17 characters]</span>
        </div>
        <div class="input-group">
            <textarea  id="description" name="description"  placeholder="Enter Description"  rows="5" cols=38" oninput="updateCounter('description')"></textarea>
            <span id="description-counter" class="counter">0 characters</span>
             <span id="iconname-counter" class="counter">[49 to 74 characters]</span>
        </div>
        <button type="submit">Add Service</button>
    </form>

    <script>
        function updateCounter(inputId) {
            const inputElement = document.getElementById(inputId);
            const counterElement = document.getElementById(inputId + '-counter');
            counterElement.textContent = inputElement.value.length + ' characters';
        }
    </script>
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