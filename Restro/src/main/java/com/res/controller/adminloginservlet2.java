package com.res.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.mysql.cj.xdevapi.Result;
import com.res.service.adminloginServiceImp;


@WebServlet("/adminloginservlet2")
public class adminloginservlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
    //private String result;
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
      
		HttpSession session = request.getSession();
		
		String username = request.getParameter("username");
	    String password = request.getParameter("password");
	    
	    adminloginServiceImp adminloginServiceimp = new adminloginServiceImp();
	    String result=adminloginServiceimp.adminloginService2(username, password);
	    
	    if ("Exist".equals(result)) {
	        session.setAttribute("adminUser", username);
	        response.sendRedirect("admin.jsp");
	    } else {
	        session.setAttribute("msg", "Invalid Username or Password");
	        response.sendRedirect("adminlogin.jsp");
	    }
	    
	}
     
}
