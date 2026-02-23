<%@page import="com.res.model.ServiceModulePojo"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  
  <%
  int index= Integer.parseInt(request.getParameter("index"));
  ArrayList<ServiceModulePojo> arrayList = (ArrayList<ServiceModulePojo>) session.getAttribute("serviceData");
  ServiceModulePojo sm=arrayList.get(index);
  
  %>
  
   <form action="#" method="post">
     <label>ICON</label><br>
     <input type="text" name="Icon" value="<%= sm.getIconname()%>"><br>
     
     <label>TITIL</label><br>
     <input type="text" name="title" value="<%= sm.getTitle()%>"><br>
     
     <label>DESCRIPTION</label><br>
     <textarea name="description" rows="10" cols="40" <%=sm.getDescription()%>></textarea><br>
     
     <button>Update Service</button><br>
   </form>
   
</body>
</html>