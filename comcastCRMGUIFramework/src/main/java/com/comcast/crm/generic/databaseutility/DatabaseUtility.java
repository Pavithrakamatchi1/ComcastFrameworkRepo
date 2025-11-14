package com.comcast.crm.generic.databaseutility;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.protocol.Resultset;

public class DatabaseUtility {
	Connection conn;
	
	public void getDbconnection(String url, String username, String password) {
		try {
			com.mysql.jdbc.Driver driver=new com.mysql.jdbc.Driver();
			DriverManager.registerDriver(driver);
			
			Connection conn=DriverManager.getConnection(url,username,password);
			
		}catch(Exception e) {
		
	}
}
	public void getDbconnection() {
		try {
			com.mysql.jdbc.Driver driver=new com.mysql.jdbc.Driver();
			DriverManager.registerDriver(driver);
			
			 conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/projects","root","root");
			
		}catch(Exception e) {
		
	}
}
	public void closeDbconnection() throws Throwable {
		try {
		conn.close();
	}catch(Exception e) {
	}
	
	}
	public Resultset executeConselectquery(String query) {
		ResultSet result=null;
	
		try {
	
		java.sql.Statement stat=conn.createStatement();
		result=stat.executeQuery(query);
	}catch(Exception e) {
	}
		return result;
	}
	public int executeNonselectquery(String query) {
		int result=0;
		try {
			java.sql.Statement stat=conn.createStatement();
			result=stat.executeUpdate(query);
		}catch(Exception e) {
			}
		return result;
		}
	}