<%
String message = (String) session.getAttribute("msg");
if (message != null) {
%>
    <p style="color: green; font-weight: bold;"><%= message %></p>
<%
    session.removeAttribute("msg");
}
%>
