package com.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class CarCompany {

	@Id
	private int CC_id;
	private String CC_name;

	@OneToMany(mappedBy = "cc")
	private List<Cars> car;

	public CarCompany() {

	}

	public CarCompany(int cC_id, String cC_name, List<Cars> car) {
		super();
		CC_id = cC_id;
		CC_name = cC_name;
		this.car = car;
	}

	public int getCC_id() {
		return CC_id;
	}

	public void setCC_id(int cC_id) {
		CC_id = cC_id;
	}

	public String getCC_name() {
		return CC_name;
	}

	public void setCC_name(String cC_name) {
		CC_name = cC_name;
	}

	public List<Cars> getCar() {
		return car;
	}

	public void setCar(List<Cars> car) {
		this.car = car;
	}

	@Override
	public String toString() {
		return "CarCompany [CC_id=" + CC_id + ", CC_name=" + CC_name + ", car=" + car + "]";
	}

}
