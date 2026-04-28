package calpackage;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class DivisionServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession sde=req.getSession();
		int a=(int)sde.getAttribute("d");
		int b=a/2;PrintWriter pw=resp.getWriter();
		pw.println("<html><body >"
				+ "<h1> sum of two numbers is" +b+"</h1> "
						+ "<h2>to get square click on the button</h2>"
						
						
						+ "</body></html>");
		
	}

}
