package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class YogaTeacher {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int y_id;
	String y_name;
	String y_experiance;

	public YogaTeacher() {

	}

	public YogaTeacher(int y_id, String y_name, String y_experiance) {
		super();
		this.y_id = y_id;
		this.y_name = y_name;
		this.y_experiance = y_experiance;
	}

	public int getY_id() {
		return y_id;
	}

	public void setY_id(int y_id) {
		this.y_id = y_id;
	}

	public String getY_name() {
		return y_name;
	}

	public void setY_name(String y_name) {
		this.y_name = y_name;
	}

	public String getY_experiance() {
		return y_experiance;
	}

	public void setY_experiance(String y_experiance) {
		this.y_experiance = y_experiance;
	}

	@Override
	public String toString() {
		return "YogaTeacher [y_id=" + y_id + ", y_name=" + y_name + ", y_experiance=" + y_experiance + "]";
	}

}
