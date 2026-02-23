package com.res.dao;

import java.util.ArrayList;

import com.res.model.ServiceModulePojo;

public interface ServiceDao {
    public  String saveService(String iconname, String title, String description,String created_at);
    public ArrayList<ServiceModulePojo> readAllService();
    public ArrayList<ServiceModulePojo> readFourService();
    public String deleteSerive(int id);
    
    
}
