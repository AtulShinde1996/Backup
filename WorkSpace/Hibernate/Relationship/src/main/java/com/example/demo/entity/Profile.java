package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Profile {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int proId;
	private String username;
	private String password;
	
	public Profile() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Profile(int proId, String username, String password) {
		super();
		this.proId = proId;
		this.username = username;
		this.password = password;
	}
	
	public int getProId() {
		return proId;
	}

	public void setProId(int proId) {
		this.proId = proId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Profile [proId=" + proId + ", username=" + username + ", password=" + password + "]";
	}
	
	
	
}
