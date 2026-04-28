package employeepackage;



import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AdminUpdate extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name = req.getParameter("nm");
	String email = req.getParameter("emm");
	String password = req.getParameter("pwd");
	long mobileno = Long.parseLong(req.getParameter("mno"));
	
	String department = req.getParameter("de");
	double sal = Double.parseDouble(req.getParameter("sal"));
	int age = Integer.parseInt(req.getParameter("ag"));
	
//	System.out.println("This is AdminUpdate.java");
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
		PreparedStatement p = c.prepareStatement("update employeedetails set name=?,mno=?,department=?,sal=?,age=? where email=?");
		p.setString(1, name);
		p.setLong(2, mobileno);
		
		p.setString(3, department);
		p.setDouble(4, sal);
		p.setInt(5, age);
		p.setString(6, email);
		p.executeUpdate();
		RequestDispatcher rd = req.getRequestDispatcher("/home");
		rd.forward(req, resp);
		
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
