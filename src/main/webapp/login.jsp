<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

</head>
<body>
<form action="login" method="post">
 email:<input type="text" placeholder="enter the email" name="email"><br><br>
password:<input type="text" placeholder="enter the password" name="password"><br><br>
<button type="submit"> login</button>
<%
String error = (String) request.getAttribute("error");
if(error != null){
%>
<h3 style="color:red;"><%= error %></h3>
<%
}
%>
<a href="forgot.jsp">forgotpassword</a>
</form>

</body>
</html>