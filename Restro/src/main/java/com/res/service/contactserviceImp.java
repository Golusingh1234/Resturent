package com.res.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import com.res.dao.ContactDaoImp;
import com.res.model.ContactPojo;
import com.res.validation.contactValidationImp;

public class contactserviceImp implements contactService {
    //private String result;
	@Override
	public String contactService1(String name, String email, String subject, String message) {
		try {
			contactValidationImp contactValidationImp = new contactValidationImp();
			String validationResult=contactValidationImp.contactValidatn(name, email, subject, message);
			
			System.out.println("DEBug:: validationImp=="+validationResult+" ");
			 if (validationResult != null && validationResult.trim().equalsIgnoreCase("valid")) {
	                // now save
	                contactService2(name, email, subject, message);
	                return validationResult = "Success";
	            } else {
	                // return the validation error message so the servlet can display to user
	                return validationResult == null ? "Validation failed" : validationResult;
	            }
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return "please fill all field::";
	}
	@Override
/**
	public String contactService2(String name, String email, String subject, String message ) {
		try {
			String datetime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
			contactdaoImp contactdaoImp = new contactdaoImp();
			result = contactdaoImp.saveContact(name, email, subject, message, datetime);
			
 		} catch (Exception e) {
			result="service error";
			e.printStackTrace();
		}
		return result;
*/
	public String contactService2(String name, String email, String subject, String message ) {
		String result ="service error";
		try {
			  String datetime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
	            System.out.println("DEBUG: saving with datetime = " + datetime);
	            
			ContactDaoImp contactdaoImp = new ContactDaoImp();
			result = contactdaoImp.saveContact(name, email, subject, message, datetime);
			
			System.out.println("DeBUg Dao returened-->"+result);
			
 		} catch (Exception e) {
			result="service error";
			e.printStackTrace();
		}
		return result;
	}
	@Override
	public ArrayList<ContactPojo> readContactServie() {
		
		ArrayList<ContactPojo> arrayList=null;
		try {
			
			ContactDaoImp contactdaoImp = new ContactDaoImp();
			arrayList = contactdaoImp.readContact();
			
			
			 
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return arrayList;
	}
	@Override
	public String deleteService(String customer_id) {
		try {
			int intcustomer_id = Integer.parseInt(customer_id);
			ContactDaoImp contactDaoImp = new ContactDaoImp();
			String result = contactDaoImp.deleteContact(intcustomer_id);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "result";
	}

}
