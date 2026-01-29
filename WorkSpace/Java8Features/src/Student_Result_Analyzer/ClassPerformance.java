package Student_Result_Analyzer;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ClassPerformance {

	public double averageMark(List<Student>list) {
	return	list.stream()
		.mapToDouble(s->s.getMarks()).average().getAsDouble();
	}
	
	public Student higestMark(List<Student>list) {
		 Student student = list.stream()
		 .max(Comparator.comparing(Student::getMarks))
		 .get();
		 return student;
	}
	
	public String countGrade(Student s) {
		 long marks = s.getMarks();

		    if (marks >= 60) return "A";
		    else if (marks >= 50) return "B";
		    else if (marks >= 35) return "C";
		    else return "Fail";	}
	
	public static void main(String[] args) {
		ClassPerformance p=new ClassPerformance();
		List<Student>list=Arrays.asList(new Student("Atul", 90),
				new Student("Harshal", 66),
				new Student("Prakash",55));
		
		
	}
}
