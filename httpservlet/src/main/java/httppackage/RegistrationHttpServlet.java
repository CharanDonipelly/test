package httppackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegistrationHttpServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
		// TODO Auto-generated method stub
	
	{
		String s=req.getParameter("nm");
		int n=Integer.parseInt(req.getParameter("ag"));
		System.out.println("name is :"+s);
		System.out.println("age is :"+n);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
//			System.out.println("connection successful");
			Statement st=con.createStatement();
			st.execute("insert into demo.userdetails values('"+s+"',"+n+")");
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		PrintWriter pw=resp.getWriter();
		pw.println("<html><body bgcolor='aqua'>"+"<form style='height:400px'><h1 style='color:red'> Your data is submitted</h1></form>"
				+"</body></html>"
				);
	}
}
