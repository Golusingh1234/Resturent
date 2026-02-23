package com.res.service;

import java.util.ArrayList;

import com.res.model.ServiceModulePojo;

public interface ServiceModuleService {
    public String  ValidateService(String iconname, String title, String description);
    public String  addService(String iconname, String title, String description);
   
    public ArrayList<ServiceModulePojo> readService();
    public ArrayList<ServiceModulePojo> readFourService();
    
    public String deleteService(String id);
    
}
