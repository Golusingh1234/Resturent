package com.res.service;

import java.util.ArrayList;

import com.res.dao.ContactDaoImp;
import com.res.dao.ServiceDaoImp;
import com.res.model.ContactPojo;
import com.res.model.ServiceModulePojo;
import com.res.validation.ServiceModuleValidationImp;

public class ServiceModuleServiceImp implements ServiceModuleService {
   // private String result;
	@Override
	public String ValidateService(String iconname, String title, String description) {
		String result;
		try {
			
			ServiceModuleValidationImp serviceModuleValidationImp = new ServiceModuleValidationImp();
		    result= serviceModuleValidationImp.servicemoduleValidation(iconname, title, description);
			
			System.out.println("Service result = " + result);

			
		} catch (Exception e) {
			result="service error";
			e.printStackTrace();
		}
		return result;
	}
	@Override
	public String addService(String iconname, String title, String description) {

	    try {
	        ServiceDaoImp dao = new ServiceDaoImp();

	        String result = dao.saveService(iconname, title, description, null);

	        System.out.println("Service result = " + result);
	        return result;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return "Service error occurred";
	    }
	}
	@Override
	public ArrayList<ServiceModulePojo> readService() {
		ArrayList<ServiceModulePojo> arrayList=null;
		try {
			ServiceDaoImp serviceDaoImp = new ServiceDaoImp();
			arrayList = serviceDaoImp.readAllService();
			 
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return arrayList;
	}
	@Override
	public ArrayList<ServiceModulePojo> readFourService() {
		ArrayList<ServiceModulePojo> arrayList=null;
		try {
			ServiceDaoImp serviceDaoImp = new ServiceDaoImp();
			arrayList = serviceDaoImp.readFourService();
			 
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return arrayList;
	}
	@Override
	public String deleteService(String id) {
		try {
			int intid = Integer.parseInt(id);
			ServiceDaoImp serviceDaoImp = new ServiceDaoImp();
			String result = serviceDaoImp.deleteSerive(intid);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "result";
	}

}
