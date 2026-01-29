package Student_Result_Analyzer;

public class Student {

	private String name;
	private long marks;
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(String name, long marks) {
		super();
		this.name = name;
		this.marks = marks;
	}
	public String getName() {
		return name;
	}
	public long getMarks() {
		return marks;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setMarks(long marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", marks=" + marks + "]";
	}
	
	
}
