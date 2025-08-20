package com.entity;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class girls {

	@Id
	private int g_id;
	private String g_name;
	private int g_age;
	private int g_std;

	@ManyToMany
	private Set<boys> by;

	public girls() {

	}

	public girls(int g_id, String g_name, int g_age, int g_std, Set<boys> by) {
		super();
		this.g_id = g_id;
		this.g_name = g_name;
		this.g_age = g_age;
		this.g_std = g_std;
		this.by = by;
	}

	public int getG_id() {
		return g_id;
	}

	public void setG_id(int g_id) {
		this.g_id = g_id;
	}

	public String getG_name() {
		return g_name;
	}

	public void setG_name(String g_name) {
		this.g_name = g_name;
	}

	public int getG_age() {
		return g_age;
	}

	public void setG_age(int g_age) {
		this.g_age = g_age;
	}

	public int getG_std() {
		return g_std;
	}

	public void setG_std(int g_std) {
		this.g_std = g_std;
	}

	public Set<boys> getBy() {
		return by;
	}

	public void setBy(Set<boys> by) {
		this.by = by;
	}

	@Override
	public String toString() {
		return "girls [g_id=" + g_id + ", g_name=" + g_name + ", g_age=" + g_age + ", g_std=" + g_std + ", by=" + by
				+ "]";
	}

}
