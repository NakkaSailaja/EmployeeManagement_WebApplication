package com.util;

public class Constraints {
	public static final String url="jdbc:mysql://localhost:3306/webproject";
	public static final String username="root";
	public static final String password="Root@";
	public static final String Insert_user="insert into users (email,password) values(?,?)";
	public static final String GetUser="select * from users where email=?";
	public static final String getAllEmployees="select * from employees";
	public static final String saveEmployees="insert into employees values(?,?,?,?,?)";

} 