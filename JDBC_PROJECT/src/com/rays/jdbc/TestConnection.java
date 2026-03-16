package com.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// step 1 Load Drive
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/carss" , "root", "root");
		
		// step 2 make connection
		System.out.println("Connection Esteblished Succesfully: " +conn.getCatalog());
		
		// step 3 create statement
 	    Statement stmt = conn.createStatement();
 	    
 	    // step 4 
 	    ResultSet rset = stmt.executeQuery("select * from carss");
 	    
 	    while (rset.next()) {
 	    	System.out.print(rset.getInt(1));
 	    	System.out.print("\t"+rset.getString(2));
 	    	System.out.print("\t"+rset.getString(3));
 	    	System.out.print("\t"+rset.getInt(4));
 	    	System.out.println("\t"+rset.getInt(5));   	    
 	    }
		
	}
}
