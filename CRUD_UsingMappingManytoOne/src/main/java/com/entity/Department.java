package com.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Department {

	@Id
	private int Dept_id;
	private String Dept_name;

	@OneToMany(mappedBy = "dept")
	private List<Employee> emp;

	public Department() {

	}

	public Department(int dept_id, String dept_name, List<Employee> emp) {
		super();
		Dept_id = dept_id;
		Dept_name = dept_name;
		this.emp = emp;
	}

	public int getDept_id() {
		return Dept_id;
	}

	public void setDept_id(int dept_id) {
		Dept_id = dept_id;
	}

	public String getDept_name() {
		return Dept_name;
	}

	public void setDept_name(String dept_name) {
		Dept_name = dept_name;
	}

	public List<Employee> getEmp() {
		return emp;
	}

	public void setEmp(List<Employee> emp) {
		this.emp = emp;
	}

	@Override
	public String toString() {
		return "Department [Dept_id=" + Dept_id + ", Dept_name=" + Dept_name + ", emp=" + emp + "]";
	}
}
