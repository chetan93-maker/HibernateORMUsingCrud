package com.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "EmployeeDetails")
public class Employee {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int EmpID;
	@Column(name = "EmpFullName")
	String EmpName;
	String Position;
	int Experiance;
	String Department;
	public int getEmpID() {
		return EmpID;
	}
	public void setEmpID(int empID) {
		EmpID = empID;
	}
	public String getEmpName() {
		return EmpName;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	public String getPosition() {
		return Position;
	}
	public void setPosition(String position) {
		Position = position;
	}
	public int getExperiance() {
		return Experiance;
	}
	public void setExperiance(int experiance) {
		Experiance = experiance;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}

	public Employee() {
		
	}
	public Employee(int empID, String empName, String position, int experiance, String department) {
		super();
		EmpID = empID;
		EmpName = empName;
		Position = position;
		Experiance = experiance;
		Department = department;
	}
	@Override
	public String toString() {
		return "Employee [EmpID=" + EmpID + ", EmpName=" + EmpName + ", Position=" + Position + ", Experiance="
				+ Experiance + ", Department=" + Department + "]";
	}
}
