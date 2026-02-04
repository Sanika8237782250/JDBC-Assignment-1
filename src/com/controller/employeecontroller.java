package com.controller;

import java.util.ArrayList;

import com.entity.employee;
import com.service.employeeservice;

public class employeecontroller {
	
employeeservice service=new employeeservice();
public String saveemployee(employee employee) {
	String msg=service.saveemployee(employee);
	return msg;
}
   public String updateemployee(employee employee) {
	   String msg=service.updateemployee(employee);
	   return msg;
	   
   }
   public employee getById(int id) {
	   employee employee=service.getById(id);
	   return employee;
   }
   public ArrayList<employee>  getAll() {
	   ArrayList<employee> emp=service.getAllEmployee();
	   return emp;
   }
   public String delete(int id) {
	   return service.delete(id);
   }
}
