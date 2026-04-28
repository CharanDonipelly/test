package servletchaininglogin;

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

public class NewProgram extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=req.getParameter("em");
		String pwd=req.getParameter("pass");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
//			System.out.println("connection successful");
//			Statement st=con.createStatement();
//			st.execute("insert into demo.servlet values('"+email+"','"+pwd+"')");
			PreparedStatement ps=con.prepareStatement("select * from servlet where email=? and password=? ");
			ps.setString(1, email);
			ps.setString(2, pwd);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				RequestDispatcher rd=req.getRequestDispatcher("home.html");
				rd.forward(req, resp);
			}
			else {
				PrintWriter pw=resp.getWriter();
				pw.println("<html><body>"
						+ "Invalid email and password"
						+ "</body></html>");
				RequestDispatcher rd=req.getRequestDispatcher("demo.html");
				rd.include(req, resp);
				
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
