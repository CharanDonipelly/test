package servletchaininglogin;


import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("em");
		String pwd=req.getParameter("pass");
//		String s="insert into demo.emp values('"+email+"')";
		try {
			Class.forName("com.mysql.jdbc.cj.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			Statement st=con.createStatement();
//			System.out.println("connection successfull");
			st.execute("insert into demo.emp values('"+email+"','"+pwd+"')");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(email.equals("charan@gmail.com") && pwd.equals("charan@123"))
		{
			RequestDispatcher rd=req.getRequestDispatcher("home.html");
			rd.forward(req, resp);
		}
		else {
			RequestDispatcher rd=req.getRequestDispatcher("demo.html");
			rd.forward(req, resp);
			
		}
		
	}

}
