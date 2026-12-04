package com.currencyforwarddemo.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.annotation.WebInitParam;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns="/dollar", 
			initParams = @WebInitParam(name="DRATE", value="50"))

public class DollarServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public DollarServlet() {
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter pw = response.getWriter();

        int amount = Integer.parseInt(request.getParameter("txtAmount"));
        
        ServletContext context = getServletContext();
        String msg = context.getInitParameter("MESSAGE");
        
        ServletConfig config = getServletConfig();
        int rate = Integer.parseInt(config.getInitParameter("DRATE"));

        int ans = amount / rate;

        pw.println("<h1>"+msg+" User "+amount+" rupees in Dollars is : "+ans+"</h1>");
    }
}