package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Home {
	@Id
	int h_id;
	String h_type;

	public Home() {

	}

	public Home(int h_id, String h_type) {
		super();
		this.h_id = h_id;
		this.h_type = h_type;
	}

	public int getH_id() {
		return h_id;
	}

	public void setH_id(int h_id) {
		this.h_id = h_id;
	}

	public String getH_type() {
		return h_type;
	}

	public void setH_type(String h_type) {
		this.h_type = h_type;
	}

	@Override
	public String toString() {
		return "Home [h_id=" + h_id + ", h_type=" + h_type + "]";
	}

}
