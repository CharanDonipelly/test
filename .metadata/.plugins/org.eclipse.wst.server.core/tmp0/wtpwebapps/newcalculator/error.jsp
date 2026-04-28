<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="red">

<%
if(response.getStatus()== 500)
{
%>
<%=exception.getMessage() %>


%>	
<% 
}else
{%>
<a href="index.html"> homme page</a>
	<%
	
}
	%>





<%

%>
</body>
</html>