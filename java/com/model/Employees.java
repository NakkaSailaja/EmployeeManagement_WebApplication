package com.model;

public class Employees {
	private int empId;
	private String name;
	private String email;
	private int age;
	private int salary;
	
	
	public Employees() {
		
	}
	public Employees(int empId,String name,String email,int age,int salary){
		this.empId=empId;
		this.name=name;
		this.email=email;
		this.age=age;
		this.salary=salary;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employees [empId=" + empId + ", name=" + name + ", email=" + email + ", age=" + age + ", salary="
				+ salary + "]";
	}
	

}
