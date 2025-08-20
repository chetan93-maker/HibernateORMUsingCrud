package com.entity;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class boys {

	@Id
	private int b_id;
	private String b_name;
	private int b_age;
	private String b_std;
	
	@ManyToMany
	private Set<girls> gr;

	public boys() {
		
	}

	public boys(int b_id, String b_name, int b_age, String b_std, Set<girls> gr) {
		super();
		this.b_id = b_id;
		this.b_name = b_name;
		this.b_age = b_age;
		this.b_std = b_std;
		this.gr = gr;
	}

	public int getB_id() {
		return b_id;
	}

	public void setB_id(int b_id) {
		this.b_id = b_id;
	}

	public String getB_name() {
		return b_name;
	}

	public void setB_name(String b_name) {
		this.b_name = b_name;
	}

	public int getB_age() {
		return b_age;
	}

	public void setB_age(int b_age) {
		this.b_age = b_age;
	}

	public String getB_std() {
		return b_std;
	}

	public void setB_std(String b_std) {
		this.b_std = b_std;
	}

	public Set<girls> getGr() {
		return gr;
	}

	public void setGr(Set<girls> gr) {
		this.gr = gr;
	}

	@Override
	public String toString() {
		return "boys [b_id=" + b_id + ", b_name=" + b_name + ", b_age=" + b_age + ", b_std=" + b_std + ", gr=" + gr
				+ "]";
	}
	
}
