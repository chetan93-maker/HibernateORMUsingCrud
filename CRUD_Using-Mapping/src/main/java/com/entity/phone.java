package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class phone {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int ph_id;
	String ph_name;
	String ph_company;

	@OneToOne
	Person ps;

	public phone() {

	}

	public phone(int ph_id, String ph_name, String ph_company, Person ps) {
		super();
		this.ph_id = ph_id;
		this.ph_name = ph_name;
		this.ph_company = ph_company;
		this.ps = ps;
	}

	public int getPh_id() {
		return ph_id;
	}

	public void setPh_id(int ph_id) {
		this.ph_id = ph_id;
	}

	public String getPh_name() {
		return ph_name;
	}

	public void setPh_name(String ph_name) {
		this.ph_name = ph_name;
	}

	public String getPh_company() {
		return ph_company;
	}

	public void setPh_company(String ph_company) {
		this.ph_company = ph_company;
	}

	public Person getPs() {
		return ps;
	}

	public void setPs(Person ps) {
		this.ps = ps;
	}

	@Override
	public String toString() {
		return "phone [ph_id=" + ph_id + ", ph_name=" + ph_name + ", ph_company=" + ph_company + ", ps=" + ps + "]";
	}

}
