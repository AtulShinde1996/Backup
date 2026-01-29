package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Order {

	@Id@GeneratedValue(strategy = GenerationType.IDENTITY)
	int orderId;
	String orderDiscription;
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Order(int orderId, String orderDiscription) {
		super();
		this.orderId = orderId;
		this.orderDiscription = orderDiscription;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getOrderDiscription() {
		return orderDiscription;
	}
	public void setOrderDiscription(String orderDiscription) {
		this.orderDiscription = orderDiscription;
	}
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", orderDiscription=" + orderDiscription + "]";
	}
	
}
