package employeepackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class DeleteServlet extends HttpServlet {
	
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 String email = req.getParameter("email");

	        resp.setContentType("text/html");
	        PrintWriter pw = resp.getWriter();
	        
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
	            PreparedStatement ps = con.prepareStatement("delete from demo.employeedetails where email=?");
	            ps.setString(1, email);

	            int rowsAffected = ps.executeUpdate();

	            if (rowsAffected > 0) {
	                pw.println("<script>alert('Account deleted successfully.'); window.location='signup.html';</script>");
	            } else {
	                pw.println("<script>alert('No account found to delete.'); window.location='signup.html';</script>");
	            }

	        } catch (Exception e) {
	            pw.println("<h3>Error: " + e.getMessage() + "</h3>");
	            e.printStackTrace(pw);
	        }

	 }
}
