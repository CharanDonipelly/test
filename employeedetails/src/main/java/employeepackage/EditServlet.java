package employeepackage;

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
import javax.servlet.http.HttpSession;

public class EditServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession();
		String em=(String) session.getAttribute("email");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			PreparedStatement ps=con.prepareStatement("select * from demo.employeedetails where email=?  ");
			ps.setString(1, em);
//			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
//			RequestDispatcher rd=req.getRequestDispatcher("home.html");
//			rd.forward(req, resp);
				PrintWriter pw=resp.getWriter(); 
				pw.println("<html><body>"+"<form action='retrieve' method='post'>"
						+ "<label>name</label>"
						+ "<input type='text' name='nm' value='"+rs.getString(1)+"' > <br>"
						+ "<label>email</label>"
						+ "<input type='text' name='emm' value='"+em+"' readonly> <br>"
						+ "<label>password</label>"
						+ "<input type='password' name='pwd' value='"+rs.getString(3)+"'  > <br>"
						+ "<label>mobileno</label>"
						+ "<input type='number' name='mno' value='"+rs.getLong(4)+"'  > <br>"
						+ "<label>department</label>"
						+ "<input type='text' name='dep' value='"+rs.getString(5)+"'  > <br>"
						+ "<label>salary</label>"
						+ "<input type='text' name='sal' value='"+rs.getDouble(6)+"'  > <br>"
						+ "<label>age</label>"
						+ "<input type='text' name='ag' value='"+rs.getInt(7)+"'  > <br>"
								+ "<button type='submit' >Update</button <br>" );
			
			}
			else {
				PrintWriter pw=resp.getWriter();
				pw.println("<html><body>"
						+ "<h1> enter valid details</h1>"
						+ "</body></html>");
				RequestDispatcher rd=req.getRequestDispatcher("loginpages.html");
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

}
