package CSV_Files;

import com.opencsv.bean.CsvBindAndJoinByName;
import com.opencsv.bean.CsvBindByName;

public class Employee {

    @CsvBindByName(column = "name")
	private String name;
    @CsvBindByName(column = "id")
	private int id;
    @CsvBindByName(column = "mobno")
	private long mobno;
    
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Employee(String name, int id, long mobno) {
		super();
		this.name = name;
		this.id = id;
		this.mobno = mobno;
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
	public long getMobno() {
		return mobno;
	}
	public void setMobno(long mobno) {
		this.mobno = mobno;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", mobno=" + mobno + "]";
	}
    
    
	
}
