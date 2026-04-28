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

public class AdminServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		String name=req.getParameter("name");
		String email=req.getParameter("em");
		String pwd=req.getParameter("pass");
//		String mbnum=req.getParameter("mn");
//		String dept=req.getParameter("dept");
//		int sal=Integer.parseInt(req.getParameter("sal"));
//		String dob=req.getParameter("dob");
		Connection con=null;
		PreparedStatement pst=null;
		ResultSet rs=null;
		if (email.equals("admin@gmail.com") && pwd.equals("admin@123")) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			pst=con.prepareStatement("select * from employeedetails where email=? and pwd=?");
			pst.setString(1, email);
			pst.setString(2, pwd);
			rs=pst.executeQuery();
			if(rs.next()) {

                rs.close();
                pst.close();

                pst = con.prepareStatement("select * FROM demo.employeedetails");
                rs = pst.executeQuery();

                PrintWriter pw = resp.getWriter();
                resp.setContentType("text/html");
                pw.println("<html><body bgcolor='lightblue'>");
                pw.println("<h2>Employee Details</h2>");
                pw.println("<table border='1' width='100%'>");
                pw.println("<tr><th>Name</th><th>Email</th><th>pwd</th><th>mno</th><th>Department</th><th>sal</th><th></th><th>Actions</th></tr>");

                while (rs.next()) {
                	 String name = rs.getString(1);
//                     String email = rs.getString(2);
                     String password = rs.getString(3);
                     Long mobileno = rs.getLong(4);
                     
                     String department = rs.getString(5);
                     double sal = rs.getDouble(6);
                     int age = rs.getInt(7);

                    pw.println("<tr>");
                    pw.println("<td>" + rs.getString("name") + "</td>");
                    pw.println("<td>" + rs.getString("email") + "</td>");
                    pw.println("<td>" + rs.getString("pwd") + "</td>");
                    pw.println("<td>" + rs.getLong("mno") + "</td>");
                    pw.println("<td>" + rs.getString("department") + "</td>");
                    pw.println("<td>" + rs.getDouble("sal") + "</td>");
                    pw.println("<td>" + rs.getInt("age") + "</td>");
                    pw.println("<td>");
                    pw.println("<form method='post' action='EditEmployee'>"
                    		+  "<div class='row'>"
                    		+ "<input type='hidden' name='email' value='" + email + "'/>"
                    		+ "                        <div class='cell'>" + name + "</div>"
                    		+ "                       <div class='cell'>" + email + "</div>"
                    		+ "                        <div class='cell'>" + password + "</div>"
                    		+ "                        <div class='cell'>" + mobileno + "</div>"
                    		             
                    		+ "                        <div class='cell'>" + department + "</div>"
                    		+ "                        <div class='cell'>" + sal + "</div>"
                    		+ "                        <div class='cell'>" + age + "</div>"
                    		+ "                        <div class='cell'><button type='submit'>Edit</button></div>"
                    		+ "                        </form>"
                    		+ "                        <form method='post' action='DeleteEmployee' onsubmit='return '>" // Added confirmationrn"
                    		+ "                        <input type='hidden' name='email' value='" + email + "'/>"
                    		+ "                        <div class='cell'><button type='submit'>Delete</button></div>"
                    		+ "                        </div></form>"
                    		            
                    		+ "");
                    pw.println("</tr>");
                    HttpSession session = req.getSession();
                    session.setAttribute("email", email);
                    session.setAttribute("name", rs.getString("name"));
                    session.setAttribute("password", pwd);
                }

                pw.println("</table></body></html>");
			}
			
			
			else {
				PrintWriter pw = resp.getWriter();
				pw.println("<html><body><h1>Invalid admin email or password</h1>"
						+ "</body></html>");
				RequestDispatcher rd=req.getRequestDispatcher("/adminlogin");
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(rs!=null && pst!=null && con!=null) {
				try {
					rs.close();
					pst.close();
					con.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
				
			}
		}
	}
}