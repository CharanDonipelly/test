package servletlifecycle;

import java.io.IOException;


import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet( urlPatterns = "/life",loadOnStartup = 4)


public class LifeCycle extends GenericServlet{
	public LifeCycle()
	{
	System.out.println("first phase executed s1");	
	}
	@Override
	public void init() throws ServletException {
		System.out.println("second phase executed s1");
	}
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher rd=req.getRequestDispatcher("/cycle");
		rd.forward(req, resp);
	}
	
	
	  
	
	  

	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		System.out.println("third phase executed s1");
		System.out.println(req.getParameter("nm"));
		
	}
	@Override
	public void destroy() {
		System.out.println("fourth phase executed s1");
	}

}
