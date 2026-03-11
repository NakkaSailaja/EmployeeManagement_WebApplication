package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.Users;
import com.util.Constraints;
import com.util.DbConnection;

public class UserDao {
	
	public void saveUser(Users users) throws ClassNotFoundException, SQLException {
		Connection connection=DbConnection.getDbConnection();
		PreparedStatement preparedstatement;
		try {
			preparedstatement = connection.prepareStatement(Constraints.Insert_user);
			preparedstatement.setString(1,users.getEmail());
			preparedstatement.setString(2,users.getPassword());
			preparedstatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}
	public boolean validateusers(Users users) {
		Connection connection;
		try {
			connection = DbConnection.getDbConnection();
		PreparedStatement preparestatement=connection.prepareStatement(Constraints.GetUser);
		preparestatement.setString(1, users.getEmail());
		ResultSet rs=preparestatement.executeQuery();
		String email=null;
		String password=null;
		while(rs.next()) {
			email=rs.getString(1);
			password=rs.getString(2);
		}
		return (users.getEmail().equals(email)&& users.getPassword().equals(password));
		}
		catch(Exception e){
			System.out.println(e);
			
		}

		
		return false;
	}
}
