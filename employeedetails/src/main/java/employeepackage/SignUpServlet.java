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

public class SignUpServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("nm");
		
		String email=req.getParameter("emm");
		String password=req.getParameter("pwd");
		long mobileno=Long.parseLong(req.getParameter("mno"));
		String department=req.getParameter("dep");
		double salary=Double.parseDouble(req.getParameter("sal"));
		int age=Integer.parseInt(req.getParameter("ag"));
		Connection con=null;
		PreparedStatement ps=null;
		PrintWriter pw=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			 ps=con.prepareStatement("select * from demo.employeedetails where email=? and pwd=? ");
				ps.setString(1, email);
				ps.setString(2, password);
				ResultSet rs=ps.executeQuery();
				if(rs.next())
				{
					pw=resp.getWriter();
					pw.println("<html><body>"
							+ "<h1>Already existed</h1>"
							+ "</body></html>");
					RequestDispatcher rd=req.getRequestDispatcher("loginpage.html");
					rd.include(req, resp);
				}
				else {
			 ps=con.prepareStatement("insert into demo.employeedetails values(?,?,?,?,?,?,?)");
			ps.setString(1, name);
			
			ps.setString(2, email);
			ps.setString(3, password);
			ps.setLong(4, mobileno);
			ps.setString(5, department);
			ps.setDouble(6, salary);
			ps.setInt(7, age);
			ps.executeUpdate();
			RequestDispatcher rd=req.getRequestDispatcher("loginpage.html");
			rd.include(req, resp);
			
				}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
