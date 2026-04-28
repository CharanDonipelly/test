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

public class LoginServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("em");
		String password=req.getParameter("pass");
		HttpSession ses=req.getSession();
		ses.setAttribute("email",email);
		ses.setAttribute("password", password);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			PreparedStatement ps=con.prepareStatement("select * from demo.employeedetails where email=? and pwd=? ");
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
//			RequestDispatcher rd=req.getRequestDispatcher("home.html");
//			rd.forward(req, resp);
				PrintWriter pw=resp.getWriter(); 
				pw.println("<html><body>"+"<form action='fetch' method='post'>"
						+ "<label>name</label>"
						+ "<input type='text' name='nm' placeholder='"+rs.getString(1)+"' readonly> <br>"
						+ "<label>email</label>"
						+ "<input type='text' name='emm' placeholder='"+rs.getString(2)+"' readonly> <br>"
						+ "<label>password</label>"
						+ "<input type='password' name='pwd' placeholder='"+rs.getString(3)+"'  readonly> <br>"
						+ "<label>mobileno</label>"
						+ "<input type='number' name='mno' placeholder='"+rs.getLong(4)+"'  readonly> <br>"
						+ "<label>department</label>"
						+ "<input type='text' name='dep' placeholder='"+rs.getString(5)+"'  readonly> <br>"
						+ "<label>salary</label>"
						+ "<input type='text' name='sal' placeholder='"+rs.getDouble(6)+"'  readonly> <br>"
						+ "<label>age</label>"
						+ "<input type='text' name='ag' placeholder='"+rs.getInt(7)+"'  readonly> <br>"
								+ "<button type='submit' formaction='edit'>edit</button> <br>"
								+ "<button type='submit' formaction='delete'>delete</button>" );
			
			}
			else {
				PrintWriter pw=resp.getWriter();
				pw.println("<html><body>"
						+ "<h1> enter valid details</h1>"
						+ "</body></html>");
				RequestDispatcher rd=req.getRequestDispatcher("loginpage.html");
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}  

}
