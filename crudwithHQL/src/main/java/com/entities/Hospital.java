package com.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Hospital{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int patientID;
    String patname;
    int patage;
    String PatDisease;
    String patSection;
	public Hospital() {
	
	}
	public Hospital(int patientID, String patname, int patage, String patDisease, String patSection) {
		super();
		this.patientID = patientID;
		this.patname = patname;
		this.patage = patage;
		PatDisease = patDisease;
		this.patSection = patSection;
	}
	public int getPatientID() {
		return patientID;
	}
	public void setPatientID(int patientID) {
		this.patientID = patientID;
	}
	public String getPatname() {
		return patname;
	}
	public void setPatname(String patname) {
		this.patname = patname;
	}
	public int getPatage() {
		return patage;
	}
	public void setPatage(int patage) {
		this.patage = patage;
	}
	public String getPatDisease() {
		return PatDisease;
	}
	public void setPatDisease(String patDisease) {
		PatDisease = patDisease;
	}
	public String getPatSection() {
		return patSection;
	}
	public void setPatSection(String patSection) {
		this.patSection = patSection;
	}
	@Override
	public String toString() {
		return "Hospital [patientID=" + patientID + ", patname=" + patname + ", patage=" + patage + ", PatDisease="
				+ PatDisease + ", patSection=" + patSection + "]";
	}
    
    

}
