package com.res.controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.res.model.ServiceModulePojo;
import com.res.service.ServiceModuleServiceImp;

/**
 * Servlet implementation class ReadFourServiceModule
 */
@WebServlet("/ReadFourServiceModule")
public class ReadFourServiceModule extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();

		ServiceModuleServiceImp serviceModuleServiceImp = new ServiceModuleServiceImp();
		ArrayList<ServiceModulePojo> arrayList = serviceModuleServiceImp.readFourService();
		session.setAttribute("check", "from servlet");
		
		if (arrayList == null || arrayList.isEmpty()) {
		    session.setAttribute("msg", "No service data found");
		} else {
		    session.setAttribute("index.jsp", arrayList);
		    response.sendRedirect("index.jsp");

		}
	}

}
