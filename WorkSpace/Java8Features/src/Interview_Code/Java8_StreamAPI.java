package Interview_Code;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8_StreamAPI {

	public static void main(String[] args) {
		List<Employee> empList = Employee.m();
		findTop3Employee(empList);
		firstNonRepeatingCharacter();
		margeList();
		System.out.println("===================");
		int[][] arr = {
	            {10, 20, 30},
	            {40, 50, 60},
	            {70, 80, 90}
	        };
		
		 int sum = 0;

	        // Sum main diagonal elements
	        for (int i = 0; i < arr.length; i++) {
	            sum += arr[i][i];  // row index = column index
	        }

	        System.out.println("Sum of diagonal elements = " + sum);
	    
	}

	static void findTop3Employee(List<Employee> empList) {
		/*
		 * Given a list of Employee(id, name, department, salary), find top 3
		 * highest-paid employees per department. If salaries tie, include all tied
		 * employees.
		 */
		
		Map<String, List<Employee>>map=empList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment));
		
//		map.forEach((k,v)->{
//			System.out.println("Departmenrt:-"+k);
//			List<Employee> top3hipaid = v.stream()
//					.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
//					.limit(3).collect(Collectors.toList());
//			top3hipaid.stream()
//			.forEach(s->System.out.println("Employee:-"+v));
//			System.out.println("------------------------------");
//		});

		
		map.forEach((dept, employees) -> {
		    System.out.println("Department:- " + dept);

		    List<Employee> sorted =
		        employees.stream()
		            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
		            .collect(Collectors.toList());

		    double thirdSalary =
		        sorted.size() >= 3 ? sorted.get(2).getSalary() : Double.MIN_VALUE;

		    sorted.stream()
		        .filter(e -> e.getSalary() >= thirdSalary)
		        .forEach(e -> System.out.println("Employee:- " + e));

		    System.out.println("------------------------------");
		});

		
	}
	
	
	static void firstNonRepeatingCharacter() {
		String input="swiss";
		String ss=Arrays.stream(input.split(""))
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet()
		.stream()
		.filter(s->s.getValue()==1)
		.map(p->p.getKey())
		.findFirst().get();
		System.out.println(ss);
	}
	
	
	static void margeList() {
		List<String> list1 = Arrays.asList("a", "b", "c");
		List<String> list2 = Arrays.asList("b", "c", "d", "c");
		
		Map<String, Long> map = Stream.concat(list1.stream(), list2.stream())
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		map.forEach((k,v)->{
			System.out.println(k+":"+v);
		});
	}
	
	static void detactDuplicateObject() {
	//	Given Employee(id, email, phone),
	//	find duplicate employees where email OR phone is same.

	//	Return duplicates as a Set<Employee>.
//		
//		Set<Employee>email=new HashSet<>();
//		Set<Employee>phone=new HashSet<>();
//		Set<Employee> duplicateEmployee=employees.stream().filter(s->!email.add(s.getEmail()) || !phone.add(s.getPhone())).collect(Collectors.toSet());
//		System.out.println(duplicateEmployee);
	}
	
	
	static void sortingMap() {
		/*	Problem:
			Sort a Map<String, Integer>:
			By value descending
			If value same → by key ascending
			Return LinkedHashMap preserving order.  */
		
		Map<String, Integer> map=new HashMap<>();
		map.entrySet().stream()
		.sorted(
				Map.Entry.<String,Integer>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
		.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(a,b)->a,LinkedHashMap::new));
		
	}
	static void FlattenNestedStructure() {
		
	}
}
