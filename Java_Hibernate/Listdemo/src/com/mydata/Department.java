package com.mydata;

import java.io.Serializable;


public class Department implements Serializable
{
	private int did;
	private String name;
	private List<String>employees;
	Department(){}
	public Department(int did, String name, List<String> employees) {
		super();
		this.did = did;
		this.name = name;
		this.employees = employees;
	}
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getEmployees() {
		return employees;
	}
	public void setEmployees(List<String> employees) {
		this.employees = employees;
	}
	@Override
	public String toString() {
		return "Department [did=" + did + ", name=" + name + "]";
	}
	

}
