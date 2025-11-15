
<%@page import="in.sp.modelclass.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Profile</title>
</head>
<body>


<%

      User user = (User) session.getAttribute("session_user");

if(user==null){
	response.sendRedirect("login.html");
}

%>
<h3>Welcome to profile</h3>

<h4>Name : <%user.getName(); %></h4>
<h4>Email : <%user.getEmail(); %></h4>

<a href = "logout"></a>
</body>
</html>