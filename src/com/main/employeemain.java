package com.main;

import java.util.ArrayList;
import java.util.Scanner;

import com.controller.employeecontroller;
import com.entity.employee;
import com.exception.employeenotfoundexception;

public class employeemain {
public static void main(String[] args) {

	
	employeecontroller controller=new employeecontroller();
	Scanner sc=new Scanner(System.in);
	while(true) {
		System.out.println("1.Save employee");
		System.out.println("2.update employee");
		System.out.println("3.get emplyee by id");
		System.out.println("4.get all employee");

		System.out.println("5.Delete by id");
		System.out.println("6.Delete All");   //truncate table employee
		System.out.println("7.Exit");
		System.out.println("Enter your choice");
		int choice=sc.nextInt();
		
		if(choice==1) {
			System.out.println("Enter id");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter name");
			String name=sc.nextLine();
			System.out.println("Enter salary");
			double salary=sc.nextDouble();
			sc.nextLine();
			System.out.println("Enter gender");
			String gender=sc.next();
			System.out.println("Enter dep");
			String dep=sc.next();
			employee e1=new employee();
			e1.setId(id);
			e1.setName(name);
			e1.setSalary(salary);
			e1.setGender(gender);
			e1.setDep(dep);
			String msg=controller.saveemployee(e1);
			System.out.println(msg);
		}
		else if(choice==2) {
			System.out.println("Enter id");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter name");
			String name=sc.nextLine();
			System.out.println("Enter salary");
			double salary=sc.nextDouble();
			sc.nextLine();
			System.out.println("Enter gender");
			String gender=sc.nextLine();
			System.out.println("Enter dep");
			String dep=sc.nextLine();
			
			employee e1=new employee();
			e1.setId(id);
			e1.setName(name);
			e1.setSalary(salary);
			e1.setGender(gender);
			e1.setDep(dep);
			String msg=controller.updateemployee(e1);
			System.out.println(msg);
		}
		else if(choice==3) {
			System.out.println("enter Id to get employee");
			int id=sc.nextInt();
			try {
			employee e1=controller.getById(id);
			System.out.println("ID      : "+e1.getId());
			System.out.println("NAME    :"+e1.getName());
			System.out.println("Salary  :"+e1.getSalary());
			System.out.println("Gender  :"+e1.getGender());
			System.out.println("Dep     :"+e1.getDep());
			System.out.println("------------------------------------------");
			}catch(employeenotfoundexception e) {
				System.out.println(e.getMessage());
			}
		}
		else if(choice==4) {
			ArrayList<employee>emp=controller.getAll();
			for(employee e1:emp) {
				System.out.println("ID      : "+e1.getId());
				System.out.println("NAME    :"+e1.getName());
				System.out.println("Salary  :"+e1.getSalary());
				System.out.println("Gender  :"+e1.getGender());
				System.out.println("Dep     :"+e1.getDep());
				System.out.println("------------------------------------------");
			}
		}
		else if(choice==5) {
			System.out.println("Enter id to to delete employee");
			int id=sc.nextInt();
			try {
			String msg=controller.delete(id);
			System.out.println(msg);
			}catch(employeenotfoundexception e) {
				System.out.println(e.getMessage());
			}
		}
		else if(choice==7) {
			System.out.println("Thankyou");
			break;
			
		}else {
			System.out.println("Invalid choice");
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	employee e=new employee();
//	e.setId(1);
//	e.setName("laxman");
//	e.setDep("sales");
//	e.setGender("male");
//	e.setSalary(40400);
//	
//	String msg=controller.updateemployee(e);
//	System.out.println(msg);
//	String msg=controller.saveemployee(e);
//	System.out.println(msg);
}
}
