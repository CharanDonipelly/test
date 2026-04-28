package servletconnection;

import java.sql.Statement;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class DemoServletProgram extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		String s=req.getParameter("nm");
		int id=Integer.parseInt(req.getParameter("id"));
//		String s1=req.getParameter("em");
//		String  s2=req.getParameter("ps");
//		int contact=Integer.parseInt(req.getParameter("con"));
		System.out.println("User Details");
		System.out.println("name: "+s+","+" id: "+id);
		Connection con=null;
		Statement st=null;
	
	
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			 st= con.createStatement();
			st.execute("insert into demo.std values('"+s+"',"+id+")");
//			st.execute("insert into demo.std values(id,1)");
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			if(st!=null)
			{
				try {
					st.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(con!=null)
			{
				try {
					con.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		}
		PrintWriter pw=resp.getWriter();
		pw.println("<html><body bgcolor='red'>"+
		"<h1  style='color='white''>Response Submitted Successfully</h1>"+
				"</body></html>");
	}

}
