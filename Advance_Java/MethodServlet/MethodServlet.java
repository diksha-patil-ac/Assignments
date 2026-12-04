package com.cdac.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns="/welcome", loadOnStartup=1)
public class MethodServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
          
    public MethodServlet() {
        System.out.println("inside constructor()");
    }

	public void init(ServletConfig config) throws ServletException {
		System.out.println("inside init()"+ this.getClass().getSimpleName());
	}

	public void destroy() {
		System.out.println("inside destroy()"+ this.getClass().getSimpleName());
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("inside doGet()"+ this.getClass().getSimpleName());
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("inside doPost()"+ this.getClass().getSimpleName());
	}
	
	@Override
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("inside doDelete()"+ this.getClass().getSimpleName());
	}
	
	@Override
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("inside doPut()"+ this.getClass().getSimpleName());
	}

}
