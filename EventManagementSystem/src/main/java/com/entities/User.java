package com.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int userID;
	String username;
	int Pass;
	
	public int getUserID() {
		return userID;
	}
	public void setUserID(int userID) {
		this.userID = userID;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public int getPass() {
		return Pass;
	}
	public void setPass(int Pass) {
		this.Pass = Pass;
	}
	public User() {
		
	}
	public User(int userID, String username, int Pass) {
		super();
		this.userID = userID;
		this.username = username;
		this.Pass = Pass;
	}
	@Override
	public String toString() {
		return "User [userID=" + userID + ", username=" + username + ", Pass=" + Pass + "]";
	}
	
	

}
