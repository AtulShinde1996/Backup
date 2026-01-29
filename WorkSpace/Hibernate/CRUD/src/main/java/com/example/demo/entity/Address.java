package com.example.demo.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;

@Embeddable
public class Address {

	@EmbeddedId
	private int pincode;
	private String tempAddress;
	private String permanentAddress;
	
	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Address(int pincode, String tempAddress, String permanentAddress) {
		super();
		this.pincode = pincode;
		this.tempAddress = tempAddress;
		this.permanentAddress = permanentAddress;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public String getTempAddress() {
		return tempAddress;
	}
	public void setTempAddress(String tempAddress) {
		this.tempAddress = tempAddress;
	}
	public String getPermanentAddress() {
		return permanentAddress;
	}
	public void setPermanentAddress(String permanentAddress) {
		this.permanentAddress = permanentAddress;
	}
	@Override
	public String toString() {
		return "Address [pincode=" + pincode + ", tempAddress=" + tempAddress + ", permanentAddress=" + permanentAddress
				+ "]";
	}
	
	
}
