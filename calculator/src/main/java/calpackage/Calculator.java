package calpackage;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Calculator extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int n1=Integer.parseInt(req.getParameter("n1"));
		int n2=Integer.parseInt(req.getParameter("n2"));
		
		int sum=n1+n2;
//		int p=1;
		int squ=sum*sum;
		
		PrintWriter pw=resp.getWriter();
		pw.println("<html><body >"
				+ "<h1> sum of two numbers is" +sum+"</h1> "
						+ "<h2>to get square click on the button</h2>"
						+ "<form action='sq' method='get'>"
						+ "<button >square</button>"
						
						+ "</body></html>");
		HttpSession ses=req.getSession();
		ses.setAttribute("s", sum);
		
	
		
	
		
		
		
		
		
	}
	

}
