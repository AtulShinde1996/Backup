package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="client_details")
public class Client {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer clientNo;
	
	@NotNull(message="name is Blank")
	private String clientName;
	
	@Email(message = "invalid email id")
	private String email;

	public Client() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	public Client(Integer clientNo, @NotNull(message = "name is Blank") String clientName,
			@Email(message = "invalid email id") String email) {
		super();
		this.clientNo = clientNo;
		this.clientName = clientName;
		this.email = email;
	}



	public Integer getClientNo() {
		return clientNo;
	}



	public void setClientNo(Integer clientNo) {
		this.clientNo = clientNo;
	}



	public String getClientName() {
		return clientName;
	}



	public void setClientName(String clientName) {
		this.clientName = clientName;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	@Override
	public String toString() {
		return "Client [clientNo=" + clientNo + ", clientName=" + clientName + ", email=" + email + "]";
	}



	
}
