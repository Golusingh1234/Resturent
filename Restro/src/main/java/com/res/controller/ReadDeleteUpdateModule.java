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


@WebServlet("/ReadDeleteUpdateModule")
public class ReadDeleteUpdateModule extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		
		ServiceModuleServiceImp serviceModuleServiceImp = new ServiceModuleServiceImp();
		ArrayList<ServiceModulePojo> arrayList = serviceModuleServiceImp.readService();
		if (arrayList == null || arrayList.isEmpty()) {
		    session.setAttribute("msg", "No service data found");
		} else {
		    session.setAttribute("serviceData", arrayList);
		}

		response.sendRedirect("ReadService.jsp"); // adjust path if needed

		
	}

}
