<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ include file="nav.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="cyan">

<%
long s1=Long.parseLong(request.getParameter("n1"));
long s2=Long.parseLong(request.getParameter("n2"));

long sum=s1+s2;
out.println("sum of two numbers is :"+sum);
HttpSession se=request.getSession( );
se.setAttribute("s", sum);
out.println("click for square of number");


%>
<form action="square.jsp">
<button>square</button>
</form>
</body>
</html>