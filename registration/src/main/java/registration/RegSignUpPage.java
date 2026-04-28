package registration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegSignUpPage extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name=req.getParameter("nm");
		int id=Integer.parseInt(req.getParameter("id"));
		String email=req.getParameter("emm");
		String password=req.getParameter("pwdd");
		Connection con=null;
		PreparedStatement ps=null;
		PrintWriter pw=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			 ps=con.prepareStatement("select * from registration where email=? and password=? ");
				ps.setString(1, email);
				ps.setString(2, password);
				ResultSet rs=ps.executeQuery();
				if(rs.next())
				{
					pw=resp.getWriter();
					pw.println("<html><body>"
							+ "<h1>Already existed</h1>"
							+ "</body></html>");
					RequestDispatcher rd=req.getRequestDispatcher("reglogin.html");
					rd.include(req, resp);
				}
				else {
			 ps=con.prepareStatement("insert into registration values(?,?,?,?)");
			ps.setString(1, name);
			ps.setInt(2, id);
			ps.setString(3, email);
			ps.setString(4, password);
			ps.executeUpdate();
			RequestDispatcher rd=req.getRequestDispatcher("reglogin.html");
			rd.include(req, resp);
			
				}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
