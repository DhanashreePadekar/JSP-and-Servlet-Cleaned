package com.example;

public class Employee {

	private String Id;
	private String name;
	private String password;
	
	public String getId() {
		return Id;
	}
	public void setId(String id) {
		Id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "Employee [Id=" + Id + ", name=" + name + ", password=" + password + "]";
	}
	
	
}
