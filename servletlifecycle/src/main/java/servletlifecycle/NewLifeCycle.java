package servletlifecycle;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet( urlPatterns = "/cycle",loadOnStartup = 2)

public class NewLifeCycle extends HttpServlet {
	
	public NewLifeCycle()
	{
		System.out.println("new first phase executed s2");
	}
	
	
	  
	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("new second phase executed s2 ");
	}
	@Override
	
	  
	  
	  
	protected void service(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
		System.out.println("new third phase executed s2");
	}
	@Override
	public void destroy() {
		System.out.println("new Fourth phase excuted s2");
	}
	

}
