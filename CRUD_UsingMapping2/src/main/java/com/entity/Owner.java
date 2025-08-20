package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Owner {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int ow_id;
	String ow_name;
	String ow_city;
	String ow_phone;
    
	@OneToOne
	Home h;

	public Owner() {

	}

	public Owner(int ow_id, String ow_name, String ow_city, String ow_phone, Home h) {
		super();
		this.ow_id = ow_id;
		this.ow_name = ow_name;
		this.ow_city = ow_city;
		this.ow_phone = ow_phone;
		this.h = h;
	}

	public int getOw_id() {
		return ow_id;
	}

	public void setOw_id(int ow_id) {
		this.ow_id = ow_id;
	}

	public String getOw_name() {
		return ow_name;
	}

	public void setOw_name(String ow_name) {
		this.ow_name = ow_name;
	}

	public String getOw_city() {
		return ow_city;
	}

	public void setOw_city(String ow_city) {
		this.ow_city = ow_city;
	}

	public String getOw_phone() {
		return ow_phone;
	}

	public void setOw_phone(String ow_phone) {
		this.ow_phone = ow_phone;
	}

	public Home getH() {
		return h;
	}

	public void setH(Home h) {
		this.h = h;
	}

	@Override
	public String toString() {
		return "Owner [ow_id=" + ow_id + ", ow_name=" + ow_name + ", ow_city=" + ow_city + ", ow_phone=" + ow_phone
				+ ", h=" + h + "]";
	}

}
