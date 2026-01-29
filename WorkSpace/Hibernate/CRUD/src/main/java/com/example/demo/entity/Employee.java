package com.example.demo.entity;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int empID;
	
	private String name;
	
	private String department;
	
	@Embedded
	private Address add;

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int empID, String name, String department, Address add) {
		super();
		this.empID = empID;
		this.name = name;
		this.department = department;
		this.add = add;
	}

	public int getEmpID() {
		return empID;
	}

	public void setEmpID(int empID) {
		this.empID = empID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Address getAdd() {
		return add;
	}

	public void setAdd(Address add) {
		this.add = add;
	}

	@Override
	public String toString() {
		return "Employee [empID=" + empID + ", name=" + name + ", department=" + department + ", add=" + add + "]";
	}
	
	

}
