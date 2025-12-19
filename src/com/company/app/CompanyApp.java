package com.company.app;
import com.company.admin.Department;
import com.company.hr.Employee;

public class CompanyApp {
	public static void main(String[] args) {
		Department d = new Department();
		d.setDeptId(45);
		d.setDeptName("Developer");
		Employee e = new Employee();
		e.setId(69);
		e.setName("Lokesh Chowdary");
		e.setSalary(696969.69);
		e.showDepartmentDetails();
		d.showDepartmentDetails();
	}
}
