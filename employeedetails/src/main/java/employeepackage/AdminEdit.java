package employeepackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminEdit extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String email = req.getParameter("email");
        Connection con = null;
        ResultSet rs = null;
        PreparedStatement ps = null;

        String name = null;
        String password = null;
        long mobileno = 0;
      
        String department = null;
        double sal = 0;
        int age = 0;
        
//        System.out.println("This is AdminEdit.java");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
            ps = con.prepareStatement("select * from employeedetails where email = ?");
            ps.setString(1, email);
            rs = ps.executeQuery();

            while (rs.next()) {
                name = rs.getString(1);
                email = rs.getString(2);
                password = rs.getString(3);
                mobileno = rs.getLong(4);
                
                department = rs.getString(5);
                sal = rs.getDouble(6);
                age = rs.getInt(7);
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        PrintWriter pw = resp.getWriter();
        pw.println("<html><head><style>"
                + "body { font-family: Arial, sans-serif; background-color: #eef2f3; text-align: center; padding: 50px; }"
                + "div { background: white; padding: 30px; border-radius: 12px; display: inline-block; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }"
                + "form { text-align: left; }"
                + "label { display: inline-block; width: 120px; margin-top: 10px; font-weight: bold; }"
                + "input { padding: 8px; width: 250px; margin-top: 10px; border-radius: 5px; border: 1px solid #ccc; }"
                + "button { margin-top: 20px; padding: 10px 20px; background-color: #4CAF50; color: white; font-size: 14px; border: none; border-radius: 5px; cursor: pointer; }"
                + "button:hover { background-color: #45a049; }"
                + "</style></head><body>"
                + "<div>"
                + "<form action='AdminEdit' method='post'>"
                + "<label>Name : </label><input value='" + name + "' name='na'><br>"
                + "<label>Email : </label><input value='" + email + "' readonly name='em'><br>"
                + "<label>Password : </label><input value='" + password + "' name='pwd' readonly><br>"
                		+ "<label>mno : </label><input value='" + mobileno + "' name='mno' readonly><br>"
                
                + "<label>Department : </label><input value='" + department + "' name='de'><br>"
                + "<label>Sal : </label><input value='" + sal + "' name='sal'><br>"
                + "<label>Doj : </label><input value='" + age + "' name='ag' readonly><br>"
                + "<button type='submit'>Update</button>"
                + "</form>"
                + "</div></body></html>");
    }
}

