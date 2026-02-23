package com.res.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.res.service.ServiceModuleServiceImp;


@WebServlet("/ServiceModuleServlet1")
public class ServiceModuleServlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	   
	    HttpSession session = request.getSession();
		 
		String iconname = request.getParameter("iconname");
		String title = request.getParameter("title");
		String description = request.getParameter("description");
		
		ServiceModuleServiceImp serviceModuleServiceImp = new ServiceModuleServiceImp();
		String reuslt= serviceModuleServiceImp.ValidateService(iconname, title, description);
		
		if ("valid".equals(reuslt)) {
		    // forward servlet2
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("ServiceModuleServlet2");
			requestDispatcher.forward(request, response);
			
		} else {
		    session.setAttribute("msg",reuslt != null ? reuslt : "invlaid servlet1");
		    response.sendRedirect("AddService.jsp");
		}

		
	}

}
