package employeepackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminHome extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter pw = resp.getWriter();

        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM employeedetails");

            pw.println("<html><head><title>Admin Dashboard</title><style>");
            pw.println("@import url('https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap');");
            pw.println("body { font-family: 'Roboto', sans-serif; background: linear-gradient(to right, #c2e9fb, #a1c4fd); margin: 0; padding: 0; display: flex; justify-content: center; align-items: center; min-height: 100vh; }");
            pw.println(".container { background: white; padding: 40px; border-radius: 15px; box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2); width: 90%; max-width: 1200px; }");
            pw.println("h2 { text-align: center; color: #333; margin-bottom: 30px; font-weight: 700; }");
            pw.println("table { width: 100%; border-collapse: collapse; }");
            pw.println("th, td { padding: 15px; text-align: center; border-bottom: 1px solid #ddd; }");
            pw.println("th { background-color: #4a90e2; color: white; font-size: 16px; letter-spacing: 1px; }");
            pw.println("tr:hover { background-color: #f1f9ff; transition: background-color 0.3s; }");
            pw.println(".edit, .delete { padding: 10px 20px; border: none; border-radius: 50px; color: white; font-weight: bold; cursor: pointer; transition: transform 0.3s ease, box-shadow 0.3s ease; }");
            pw.println(".edit { background: linear-gradient(135deg, #28a745, #218838); }");
            pw.println(".delete { background: linear-gradient(135deg, #dc3545, #c82333); }");
            pw.println(".edit:hover { transform: scale(1.1); box-shadow: 0 4px 15px rgba(40, 167, 69, 0.5); }");
            pw.println(".delete:hover { transform: scale(1.1); box-shadow: 0 4px 15px rgba(220, 53, 69, 0.5); }");
            pw.println("form { display: inline-block; margin: 5px; }");
            pw.println(".logout-btn { text-align: center; margin-top: 30px; }");
            pw.println(".logout-btn a { background: #007bff; color: white; padding: 12px 25px; border-radius: 30px; text-decoration: none; font-size: 16px; transition: background 0.3s; }");
            pw.println(".logout-btn a:hover { background: #0056b3; }");
            pw.println("</style></head><body>");

            pw.println("<div class='container'>");
            pw.println("<h2>Admin Dashboard - Employee Records</h2>");
            pw.println("<table>");
            pw.println("<tr><th>Name</th><th>Email</th><th>Password</th><th>Contact</th><th>Designation</th><th>Salary</th><th>Age</th><th>Address</th><th>Actions</th></tr>");

            while (rs.next()) {
                String name = rs.getString("name");
                String mail = rs.getString("email");
                String pass = rs.getString("password");
                long contact = rs.getLong("econtact");
                String desig = rs.getString("edesig");
                double salary = rs.getDouble("esal");
                int age = rs.getInt("age");
                String addr = rs.getString("eaddress");

                pw.println("<tr>");
                pw.println("<td>" + name + "</td>");
                pw.println("<td>" + mail + "</td>");
                pw.println("<td>" + pass + "</td>");
                pw.println("<td>" + contact + "</td>");
                pw.println("<td>" + desig + "</td>");
                pw.println("<td>" + salary + "</td>");
                pw.println("<td>" + age + "</td>");
                pw.println("<td>" + addr + "</td>");

                pw.println("<td>");
                pw.println("<form action='adminEdit' method='post'>");
                pw.println("<input type='hidden' name='email' value='" + mail + "'/>");
                pw.println("<button class='edit'>Edit</button>");
                pw.println("</form>");

                pw.println("<form action='adminDelete' method='post' onsubmit=\"return confirm('Are you sure you want to delete this employee?');\">");
                pw.println("<input type='hidden' name='email' value='" + mail + "'/>");
                pw.println("<button class='delete'>Delete</button>");
                pw.println("</form>");
                pw.println("</td>");
                pw.println("</tr>");
            }

            pw.println("</table>");

            pw.println("<div class='logout-btn'>");
            pw.println("<a href='adminLogin.html'>Logout</a>");
            pw.println("</div>");

            pw.println("</div>");
            pw.println("</body></html>");

        } catch (Exception e) {
            pw.println("<h3>Error loading employee details: " + e.getMessage() + "</h3>");
            e.printStackTrace(pw);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (st != null) st.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (con != null) con.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }
}
