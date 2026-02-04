package com.entity;

public class employee {
    private int id;
    private String name;
    private double salary;
    private String dep;
    private String gender;
	public  int getId() {
		return id;
	}
	public employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public employee(int id, String name, double salary, String dep, String gender) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.dep = dep;
		this.gender = gender;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDep() {
		return dep;
	}
	public void setDep(String dep) {
		this.dep = dep;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
    
    
}
