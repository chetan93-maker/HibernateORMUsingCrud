package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Employee {

	@Id
	private int emp_id;
	private String emp_name;
	private String emp_position;
	private String emp_salary;

	@ManyToOne()
	private Department dept;

	public Employee() {

	}

	public Employee(int emp_id, String emp_name, String emp_position, String emp_salary, Department dept) {
		super();
		this.emp_id = emp_id;
		this.emp_name = emp_name;
		this.emp_position = emp_position;
		this.emp_salary = emp_salary;
		this.dept = dept;
	}

	public int getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public String getEmp_position() {
		return emp_position;
	}

	public void setEmp_position(String emp_position) {
		this.emp_position = emp_position;
	}

	public String getEmp_salary() {
		return emp_salary;
	}

	public void setEmp_salary(String emp_salary) {
		this.emp_salary = emp_salary;
	}

	public Department getDept() {
		return dept;
	}

	public void setDept(Department dept) {
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", emp_name=" + emp_name + ", emp_position=" + emp_position
				+ ", emp_salary=" + emp_salary + ", dept=" + dept + "]";
	}

}
