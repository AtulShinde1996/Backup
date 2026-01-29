package Serialization_And_Deserialization;

import java.io.Serializable;

public class Student implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String name;
	private int id;
	private String std;
	private String schoolName;
	public Student(String name, int id, String std, String schoolName) {
		super();
		this.name = name;
		this.id = id;
		this.std = std;
		this.schoolName = schoolName;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getStd() {
		return std;
	}
	public void setStd(String std) {
		this.std = std;
	}
	public String getSchoolName() {
		return schoolName;
	}
	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", std=" + std + ", schoolName=" + schoolName + "]";
	}
	
	
	
	
	
}
