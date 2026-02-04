package com.service;

import java.util.ArrayList;

import com.dao.employeedao;
import com.entity.employee;
import com.exception.employeenotfoundexception;

public class employeeservice {
	
    employeedao dao=new employeedao();
    public String saveemployee(employee employee) {
    	String msg=dao.saveemployee(employee);
    	return msg;
    }
    public String updateemployee(employee employee) {
    	String msg=dao.updateemployee(employee);
    	return msg;
    }
    public employee getById(int id) {
    	employee employee=dao.getEmployeeById(id);
    	if(employee==null) {
    		throw new employeenotfoundexception("employee not found with id :"+id);
    	}
    	return employee;
    }
    public ArrayList<employee> getAllEmployee() {
    	ArrayList<employee>emp=dao.getAllEmployee();
    	return emp;
    	
    }
   
    public String delete(int id) {
    	String msg=dao.deletebyid(id);
    	if(msg==null) {
    		throw new employeenotfoundexception("employee not found with id :"+id);
    	}
    	return msg;
    	
    }
}
