<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.Connection"%>
<%@page import="java.sql.DriverManager"%>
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
String name=request.getParameter("nm");
int age=Integer.parseInt(request.getParameter("ag"));
String designation=request.getParameter("des");
Class.forName("com.mysql.cj.jdbc.Driver");
out.println("successfully connected");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
PreparedStatement ps=con.prepareStatement("insert into jsp values(?,?,?)");
ps.setString(1, name);
ps.setInt(2, age);
ps.setString(3, designation);
ps.executeUpdate();



%>
<%!
int i=100;
%>
<%=i %>


</body>
</html>