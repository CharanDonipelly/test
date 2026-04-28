<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="blue">
<%
HttpSession ses=request.getSession();
long d=(long)ses.getAttribute("b");
long divide=d/0;
out.println("division of number is "+divide);
%>

</body>
</html>