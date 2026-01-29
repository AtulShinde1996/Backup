package com.example.demo.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table()
public class School {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int schoolNumber;
	@Column(name="sc_name")
	private String schoolName;
	@Column(name="sc_address")
	private String schoolAddress;
	
	@Transient
	private Long schoolStringth;

	public School() {
		super();
		// TODO Auto-generated constructor stub
	}

	public School(int schoolNumber, String schoolName, String schoolAddress, Long schoolStringth) {
		super();
		this.schoolNumber = schoolNumber;
		this.schoolName = schoolName;
		this.schoolAddress = schoolAddress;
		this.schoolStringth = schoolStringth;
	}

	public int getSchoolNumber() {
		return schoolNumber;
	}

	public void setSchoolNumber(int schoolNumber) {
		this.schoolNumber = schoolNumber;
	}

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public String getSchoolAddress() {
		return schoolAddress;
	}

	public void setSchoolAddress(String schoolAddress) {
		this.schoolAddress = schoolAddress;
	}

	public Long getSchoolStringth() {
		return schoolStringth;
	}

	public void setSchoolStringth(Long schoolStringth) {
		this.schoolStringth = schoolStringth;
	}

	@Override
	public String toString() {
		return "School [schoolNumber=" + schoolNumber + ", schoolName=" + schoolName + ", schoolAddress="
				+ schoolAddress + ", schoolStringth=" + schoolStringth + "]";
	}
	
	
}
