package com.res.test;

import java.util.ArrayList;
import java.util.Iterator;

import com.res.dao.Connectionfactroy;
import com.res.dao.ContactDaoImp;
import com.res.dao.ServiceDaoImp;
import com.res.model.ContactPojo;
import com.res.model.ServiceModulePojo;

public class Launch {
   public static void main(String[] args) throws Exception {
	 //System.out.println(Connectionfactroy.getConnection());
	   
	   //ArrayList<ContactPojo> contact = new ContactDaoImp().readContact();
	   ServiceDaoImp serviceDaoImp = new ServiceDaoImp();
	   ArrayList<ServiceModulePojo> a1 = serviceDaoImp.readFourService();
	   
	   for(ServiceModulePojo cp: a1) {
		   System.out.println(cp.toString());
	   }
  }
}
