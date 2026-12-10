package com.databaseUtility;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;



import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtility {
	Connection con;
	public void getDatabaseConnection(String url,String username, String password) {
		try {
			Driver driver = null;
			//Driver driver= new Driver();
			DriverManager.registerDriver(driver);
			con= DriverManager.getConnection(url,username, password);
		}catch(Exception e) {
			
		}
	}
	
	public void getDatabaseConnection() throws SQLException {
		try {
			Driver driver = null;
			//Driver driver= new Driver();
			DriverManager.registerDriver(driver);
			con= DriverManager.getConnection("jsbc:mysql://localhost:3306/projects", "root", "root");
		}catch(Exception e) {
			
		}
	}
	public void CloseDatabaseConnection() throws SQLException {
		try {
		con.close();
		}catch (Exception e) {
			
		}
	}
	public ResultSet executeSelectQuery(String query) throws Throwable {
		ResultSet result=null;
		try {
			Statement stat= con.createStatement();
			result= stat.executeQuery(query);
			}catch (Exception e) {}
		return result;
	}
	public int executeNonSelectQuery(String query) {
int result= 0;
try {
	Statement stat = con.createStatement();
	result= stat.executeUpdate(query);
}catch (Exception e) {}
return result;
	}
	
}
