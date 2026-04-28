package calpackage;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SquareServlet  extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession();
		int a=(int)session.getAttribute("s");
		int squ=a*a;
		PrintWriter pw=resp.getWriter();
		pw.println("<html><body >"
				+ "<h1> sum of two numbers is" +squ+"</h1> "
						+ "<h2>to get square click on the button</h2>"
						+ "<form action='square' method='get'>"
						+ "<button >divv</button>"
						
						+ "</body></html>");
		session.setAttribute("d", squ);
	}

}
