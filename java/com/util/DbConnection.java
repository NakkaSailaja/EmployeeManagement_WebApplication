package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	private static Connection connection=null;

	public  DbConnection() {
		
	}
	public static Connection getDbConnection() throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		if(connection==null) {
		  connection=DriverManager.getConnection(Constraints.url,Constraints.username,Constraints.password);
		
	}
		return connection;

}
}
