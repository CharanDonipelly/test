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

public class UpdateServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession sde = req.getSession();
    	String oldPass = (String) sde.getAttribute("password");
    	PrintWriter pw = resp.getWriter();

        String name = req.getParameter("nm");
        String email = req.getParameter("emm"); 
        String password = req.getParameter("pwd");
        long mobileno = Long.parseLong(req.getParameter("mno"));
        String department = req.getParameter("dep");
        double salary = Double.parseDouble(req.getParameter("sal")); 
        int age = Integer.parseInt(req.getParameter("ag"));

        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");

            ps = con.prepareStatement("update employeedetails set name=?, pwd=?, mno=?, department=?, sal=?, age=? where email=?");

            ps.setString(1, name);
            ps.setString(2, password);
            ps.setLong(3, mobileno);
            ps.setString(4, department);
            ps.setDouble(5, salary);
            ps.setInt(6, age);
           
            ps.setString(7, email);

            int rowsUpdated = ps.executeUpdate();
            if (rowsUpdated > 0) {
            	if (!password.equals(oldPass)) {
                    pw.println("<html><body>"
                    		+ "<h3>Password changed. Please log in again.</h3>"+
                    		"<a href='signIn.html'>Go to Login</a>"
                    		+ "</html></body>");
                } else {
                    
                    pw.println("<html><body><h2>Details updated successfully!</h2>"
                            + "<form action='r' method='post'>"
                            + "<table cellpadding=10 width=100>"
                            + "<tr><td><label>Name</label></td><td><input type='text' name='name' value='" + name + "' readonly></td></tr>"
                            + "<tr><td><label>Email</label></td><td><input type='email' name='mail' value='" + email + "' readonly></td></tr>"
                            + "<tr><td><label>Password</label></td><td><input type='password' name='password' value='" + password + "' readonly></td></tr>"
                            + "<tr><td><label>Contact</label></td><td><input type='tel' name='contact' value='" + mobileno + "' readonly></td></tr>"
                            + "<tr><td><label>Designation</label></td><td><input type='text' name='designation' value='" + department + "' readonly></td></tr>"
                            + "<tr><td><label>Salary</label></td><td><input type='number' name='salary' value='" + salary + "' readonly></td></tr>"
                            + "<tr><td><label>Age</label></td><td><input type='number' name='age' value='" + age + "' readonly></td></tr>"
                             
                            + "<tr><td><button type='submit' formaction='edit' formmethod='post'>Edit</button></td>"
                            + "<td><button type='submit' formaction='delete' formmethod='post'>Delete</button></td></tr>"
                            + "</table></form></body></html>");
                }
            } else {
                pw.println("<h3>Update failed!</h3>");
            }

        } catch (Exception e) {
            pw.println("<h3>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        } finally {
            try { 
            	if (ps != null) ps.close(); 
            	} catch (Exception e) { 
            		e.printStackTrace(); 
            		}
            try { 
            	if (con != null) con.close(); 
            	} catch (Exception e) { 
            		e.printStackTrace(); 
            		}
        }

		
	}

}
