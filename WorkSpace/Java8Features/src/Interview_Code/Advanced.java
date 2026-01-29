package Interview_Code;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Advanced extends Employee {
	// * Find the second highest number in a list.
	void m1(List<Integer>list) {
		Integer second = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
		System.out.println(second);
	}
	
	// * Find the second lowest number in a list.
	void m2(List<Integer>list) {
		Integer secondLowest = list.stream().sorted(Comparator.naturalOrder()).skip(1).findFirst().orElse(null);
		System.out.println(secondLowest);
	}
	
	// * Get the top 3 highest salaries from a list.
	void m3(List<Employee>list) {
		List<Employee> collect = list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3).collect(Collectors.toList());
		collect.forEach(s->{
			System.out.println(s.getName());
		});
	}
	
	// Find the longest string in a list using streams.
	void m4() {
		List<String>list=Arrays.asList("proramming","laptop","kolhapur","max","Kantara","RRR");
		String string = list.stream().max(Comparator.comparing(String::length)).get();
		System.out.println(string);
	}
	
	//	 * Implement parallelStream and measure time difference vs normal stream.

	//	 * Count frequency of each element in a list using streams.
	void m5(List<Integer>list) {
		Map<Integer, Long> collect = list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	}
	//	 * Remove duplicate employees based on yearOfjoing.
	void m7(List<Employee>list) {
		Set<Integer>set=new HashSet<>();
		List<Employee> collect = list.stream().filter(s->set.add(s.getYearOfJoining())).collect(Collectors.toList());
		System.out.println(collect.size());
	}
	
	//	 * Sort a map by its values using Stream API.
	void m8(List<Employee>list) {
		LinkedHashMap<String,Double> collect = list.stream().collect(Collectors.toMap(Employee::getName, Employee::getSalary))
		.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(e,e1)->e,LinkedHashMap::new));
		
		System.out.println(collect);
	}
	
	
	//	 * Find common elements from two lists using streams.
	void m9() {
		List<Integer>list1=Arrays.asList(12,23,22,45,23,33,90);
		List<Integer>list2=Arrays.asList(12,93,22,55,23,33,10);
		
		Integer[] array = list1.stream().filter(list2::contains).toArray(Integer[]::new);
		for(int i=0;i<=array.length-1;i++) {
			System.out.println(array[i]);
		}

	}
	
	
	
	
	public static void main(String[] args) {
		Advanced a=new Advanced();
		//List<Employee>list=m();
		
		a.m3(m());
		a.m4();
		a.m7(m());
		a.m8(m());
		a.m9();
	}
}
