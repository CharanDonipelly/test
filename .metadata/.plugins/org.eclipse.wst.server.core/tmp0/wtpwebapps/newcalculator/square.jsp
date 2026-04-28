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
HttpSession ses=request.getSession();
long a=(long)ses.getAttribute("s");
long b=a*a;
out.println("square of sum is"+b);
HttpSession se=request.getSession( );
se.setAttribute("b", b);
out.println("click for division");
%>
<%-- <%
HttpSession se=request.getSession( );
se.setAttribute("b", b);
%> --%>
<form action="divide.jsp">
<button>divide</button>
</form>
</body>
</html>