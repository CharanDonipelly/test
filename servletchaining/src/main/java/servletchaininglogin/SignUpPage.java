package servletchaininglogin;

//import java.beans.Statement;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SignUpPage extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=req.getParameter("em");
		String pwd=req.getParameter("pass");
		PrintWriter pw=null;
//		pw.println("<html><head>"
//				+ "<meta http-equiv='refresh' content='1;URL=demo.html'></head>"
//				+ "<body><h2>Successfull signed up</h2></body>"
//				+"</html>");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			PreparedStatement ps=con.prepareStatement("select * from servlet where email=? and password=? ");
			ps.setString(1, email);
			ps.setString(2, pwd);
			ResultSet rs=ps.executeQuery();
		
//		PrintWriter pw=null;
		
		
		if(rs.next())
		{
			pw=resp.getWriter();
			pw.println("<html><body>"
					+ "<h1>Already existed</h1>"
					+ "</body></html>");
			RequestDispatcher rd=req.getRequestDispatcher("demo.html");
			rd.include(req, resp);
			
		}
		else {
			 ps=con.prepareStatement("insert into servlet values(?,?)");
			ps.setString(1,email);
			ps.setString(2, pwd);
			ps.executeUpdate();
			RequestDispatcher rd=req.getRequestDispatcher("demo.html");
			rd.include(req, resp);
			
		}
		
		
		
			 
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
