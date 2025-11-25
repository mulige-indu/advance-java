package org.jsp;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = "/send",loadOnStartup = 1)
public class ServletA extends GenericServlet{
	public ServletA() {
		System.out.println("Instantiation");
	}
	@Override
	public void init() throws ServletException {
		System.out.println("Initialication");
	}
	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		System.out.println("service");
	}
	@Override
	public void destroy() {
		System.out.println("Destroy");
	}
}
