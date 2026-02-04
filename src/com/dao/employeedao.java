package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.entity.employee;
import com.util.JDBCUtil;


public class employeedao {
	
	Connection con=JDBCUtil.jdbcConnection();
	private Object employee;
	public String saveemployee(employee employee) {
		try {
			PreparedStatement pst=con.prepareStatement("insert into employee values(?,?,?,?,?)");
			pst.setInt(1, employee.getId());
			pst.setString(2, employee.getName());
			pst.setDouble(3, employee.getSalary());
			pst.setString(4, employee.getGender());
			pst.setString(5, employee.getDep());
			pst.execute();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "Employee register1 succcessfully ";
	}
	//update
	
	
	public String updateemployee(employee employee) {
		try {
			PreparedStatement pst=con.prepareStatement("update employee set name=?,salary=?,dep=?,gender=? where id=?");
			pst.setString(1, employee.getName());
			pst.setDouble(2, employee.getSalary());
			pst.setString(3, employee.getDep());
			pst.setString(4, employee.getGender());
			pst.setInt(5, employee.getId());
			pst.execute();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
	
		}
		return "Employee update successfully";
	}
	public employee getEmployeeById(int id) {
		employee e1=null;
		
		try {
			PreparedStatement pst=con.prepareStatement("select * from employee where id=?");
			pst.setInt(1, id);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				int id1=rs.getInt("id");
				String name=rs.getString("name");
				Double salary=rs.getDouble("salary");
				String gender=rs.getString("gender");
				String dep=rs.getString("dep");
				e1=new employee(id1,name,salary,gender,dep);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			
		}
		return e1;
		}
	
	
	public ArrayList<employee> getAllEmployee() {
		ArrayList<employee> emp=new ArrayList<employee>();
        try {
			PreparedStatement pst=con.prepareStatement("select *from employee");
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				int id=rs.getInt("id");
				String name=rs.getString("name");
				Double salary=rs.getDouble("salary");
				String gender=rs.getString("gender");
				String dep=rs.getString("dep");
				employee e1=new employee(id,name,salary,gender,dep);
				emp.add(e1);
				}
		} catch (SQLException e) {
			e.printStackTrace();
		}
        return emp;
	}
	
	
	//delete employeebyid
public String deletebyid(int id) {
	try {
		PreparedStatement pst=con.prepareStatement("delete from employee where id=?");
		pst.setInt(1, id);
		int value=pst.executeUpdate();
		if(value>0){
			return "employee deleted successfully";
		}	
		else
		{
			return null;
		}
	} catch (SQLException e) {
		e.printStackTrace();
	}
return null;
}





}
		
	
	
	
	
	
	
	

	


