package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Employees;
import com.util.Constraints;
import com.util.DbConnection;

public class EmployeesDao {
	List<Employees> employees=new ArrayList<Employees>();
	public List<Employees> getAllEmployees() throws ClassNotFoundException, SQLException {
		Connection connection=DbConnection.getDbConnection();
		PreparedStatement statement=connection.prepareStatement(Constraints.getAllEmployees);
		ResultSet rs=statement.executeQuery();
		while(rs.next()) {
			int empId=rs.getInt(1);
			String name=rs.getString(2);
			String email=rs.getString(3);
			int age=rs.getInt(4);
			int salary=rs.getInt(5);
			Employees emp=new Employees(empId,name,email,age, salary);
			employees.add(emp);
		}
		return employees;
		
	}
	public void addEmployee(Employees employee) throws ClassNotFoundException, SQLException {
		Connection connection=DbConnection.getDbConnection();
		PreparedStatement statement=connection.prepareStatement(Constraints.saveEmployees);
		statement.setInt(1,employee.getEmpId());
		statement.setString(2, employee.getName());
		statement.setString(3, employee.getEmail());
		statement.setInt(4, employee.getAge());
		statement.setInt(5,employee.getSalary());
		statement.executeUpdate();
	}

}
