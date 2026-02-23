package com.res.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connectionfactroy {
	private static String url ="jdbc:mysql://localhost:3306/restro";  // must be restro
    private static String username="root";
    private static String password="Golu";
    private static String driver="com.mysql.cj.jdbc.Driver";
    private static Connection con;
    
    public static Connection getConnection() {
    	try {
    		Class.forName(driver);
    		con=DriverManager.getConnection(url, username,password);
    		System.out.println("database connection ");
    		
    	}catch(Exception e) {
    		 e.printStackTrace();
             System.out.println("❌ Database connection failed: " + e.getMessage());
    	}
		return con;
    	
    }
}
