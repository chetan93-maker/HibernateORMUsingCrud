package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Cars {
	
	@Id
	private int car_id;
	private String car_name;
	private String car_model;

	@ManyToOne
	private CarCompany cc;

	public Cars() {

	}

	public Cars(int car_id, String car_name, String car_model, CarCompany cc) {
		super();
		this.car_id = car_id;
		this.car_name = car_name;
		this.car_model = car_model;
		this.cc = cc;
	}

	public int getCar_id() {
		return car_id;
	}

	public void setCar_id(int car_id) {
		this.car_id = car_id;
	}

	public String getCar_name() {
		return car_name;
	}

	public void setCar_name(String car_name) {
		this.car_name = car_name;
	}

	public String getCar_model() {
		return car_model;
	}

	public void setCar_model(String car_model) {
		this.car_model = car_model;
	}

	public CarCompany getCc() {
		return cc;
	}

	public void setCc(CarCompany cc) {
		this.cc = cc;
	}

	@Override
	public String toString() {
		return "Cars [car_id=" + car_id + ", car_name=" + car_name + ", car_model=" + car_model + ", cc=" + cc + "]";
	}

}
