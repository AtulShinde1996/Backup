package Interview_Code;

import java.util.Arrays;
import java.util.HashSet;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import Student_Result_Analyzer.Student;

public class Intermediate {

	/*
	 * Find duplicate elements in a list using streams.
	 * 
	 * Find maximum and minimum values in a list using Stream API.
	 * 
	 * Convert a list of objects into a map (id → object).
	 * 
	 * Group a list of employees by department using groupingBy().
	 * 
	 * Sort employees by salary in descending order.
	 * 
	 * Convert a list of lists into a single list (flatMap).
	 * 
	 * Get the last element in a list using streams.
	 * 
	 * Convert a list to a comma-separated string using collectors.
	 * 
	 * Partition numbers into even and odd using partitioningBy().
	 * 
	 * Find average salary of employees using averaging collector.
	 */
	
	void m1(List<Integer>list) {
		Set< Integer>set=new HashSet<>();
		List<Integer> collect = list.stream().filter(s->!set.add(s)).collect(Collectors.toList());
		System.out.println(collect);
	}
	
	void m2(List<Integer>list) {
		IntSummaryStatistics collect = list.stream().collect(Collectors.summarizingInt(Integer::valueOf));
		System.out.println("Max:-"+collect.getMax());
		System.out.println("Min:-"+collect.getMin());
	}
	
	void m3() {
//		List<Student> students = Arrays.asList(
//			    new Student(1, "Atul"),
//			    new Student(2, "Rahul"),
//			    new Student(3, "Sneha")
//			);
		
		// students.stream().collect(Collectors.toMap(Student::getId,s->s));
	}
	
	void m4() {
		//Map<String,List<Employee>>depwiseEmp= employee.stream().collect(Collectors.groupingBy(Employee::getDepatment));
	}
	
	void m5() {
		//employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList());
	}
	
	void m6() {
		List<List<Integer>> list = Arrays.asList(
			    Arrays.asList(12, 43, 23),
			    Arrays.asList(67, 89),
			    Arrays.asList(45, 62, 12, 90)
			);
		List<Integer> collect = list.stream().flatMap(s->s.stream()).collect(Collectors.toList());
	}
	void m7() {
		//last element
		List<Integer> list = Arrays.asList(12, 43, 23, 67, 89, 45, 62, 12, 90);
		Integer integer = list.stream().skip(list.size()-1).findFirst().orElse(null);
		
	}
	void m8() {
		String ss="java is programming langauge";
		List<String> collect = Arrays.stream(ss.split("\\s+")).collect(Collectors.toList());
	}
	void m9() {
		List<Integer> list = Arrays.asList(12, 43, 23, 67, 89, 45, 62, 12, 90);
		Map<Boolean, List<Integer>>partition=list.stream().collect(Collectors.partitioningBy(s->s%2==0));
		List<Integer> list2 = partition.get(true);
		List<Integer> list3 = partition.get(false);
		
	}
	void m10() {
		//average salary
		//employees.stream().collect(Collectors.averaginDouble(Employee::salary));
	}
}
