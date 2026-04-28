package employeepackage;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AdminLogin extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email11 = req.getParameter("emm");
        String password1 = req.getParameter("pass");

        PrintWriter pw = resp.getWriter();

        if (email11.equals("admin@gmail.com") && password1.equals("admin@123")) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");                
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("select * from employeedetails");

                pw.println("<html><head><title>Admin Dashboard</title><style>");
                pw.println("table { width: 90%; margin: auto; border-collapse: collapse; font-family: Arial; }");
                pw.println("th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }");
                pw.println("th { background-color: #0073e6; color: white; }");
                pw.println("tr:nth-child(even) { background-color: #f2f2f2; }");
                pw.println("form { display: inline; }");
                pw.println("button { padding: 5px 10px; margin: 2px; border: none; border-radius: 5px; cursor: pointer; }");
                pw.println(".edit { background-color: #4CAF50; color: white; }");
                pw.println(".delete { background-color: #f44336; color: white; }");
                pw.println("</style></head><body><h2 style='text-align:center;'>Employee Details</h2>");
                pw.println("<table><tr><th>Name</th><th>Email</th><th>Password</th><th>Contact</th><th>Designation</th><th>Salary</th><th>Age</th><th>Actions</th></tr>");

                while (rs.next()) {
//                    String name = rs.getString("name");
//                    String mail = rs.getString("email");
//                    String pass = rs.getString("pwd");
//                    long mobileno = rs.getLong("mno");
//                    String department = rs.getString("department");
//                    double salary = rs.getDouble("sal");
//                    int age = rs.getInt("age");
////                  
//
                	String name = rs.getString(1);
                  String email = rs.getString(2);
                  String password = rs.getString(3);
                  Long mobileno = rs.getLong(4);
                  
                  String department = rs.getString(5);
                  double sal = rs.getDouble(6);
                  int age = rs.getInt(7);
                    pw.println("<tr>");
                    pw.println("<td>" + name + "</td>");
                    pw.println("<td>" + email + "</td>");
                    pw.println("<td>" + password + "</td>");
                    pw.println("<td>" + mobileno + "</td>");
                    pw.println("<td>" + department + "</td>");
                    pw.println("<td>" + sal + "</td>");
                    pw.println("<td>" + age + "</td>");
                  

                    pw.println("<td>");
                    pw.println("<form action='EditEmployee' method='post'>");
                    pw.println("<input type='hidden' name='email' value='" +email+   "'/>");
                    pw.println("<button class='edit'>Edit</button>");
                    pw.println("</form>");

                    pw.println("<form action='DeleteEmployee' method='post' onsubmit=\"return confirm('Are you sure you want to delete this employee?');\">");
                    pw.println("<input type='hidden' name='email' value='" +email+   "'/>");
                    pw.println("<button class='delete'>Delete</button>");
                    pw.println("</form>");
                    pw.println("</td>");
                    pw.println("</tr>");
                }

                pw.println("</table></body></html>");

                con.close();
            } catch (Exception e) {
                pw.println("<h3>Error loading employee details: " + e.getMessage() + "</h3>");
                e.printStackTrace(pw);
            }

        } else {
            pw.println("<html><body style='text-align:center;'>");
            pw.println("<h3 style='color:red;'>Invalid email or password!</h3>");
            pw.println("<a href='adminLogin.html'>Try Again</a>");
            pw.println("</body></html>");
        }
    }
}

