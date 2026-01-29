package Interview_Code;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Challenging extends Employee {

	List<Employee> employees = m();

	/*
	 * Write a program to merge two sorted lists using streams.
	 */

	void m1() {
		List<Integer> list1 = Arrays.asList(12, 13, 14, 15, 17);
		List<Integer> list2 = Arrays.asList(10, 11, 14, 19, 20);

		List<Integer> collect = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList());
		System.out.println(collect);

	}

	/*
	 * Find the highest paid employee in each department.
	 */
	void m2() {
		List<Employee> list = m();
		Map<String, Optional<Employee>> collect = list.stream().collect(Collectors.groupingBy(Employee::getDepartment,
				Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
		collect.forEach((k, v) -> {
			if (v.isPresent()) {
				Employee employee = v.get();
				System.out.println(k + ":" + employee.getName());
			}
		});
	}

	/*
	 * Find employees who joined after a specific date using streams.
	 */

	void m4(List<Employee> employees) {
		List<Employee> collect = employees.stream().filter(s -> s.getYearOfJoining() > 2015)
				.collect(Collectors.toList());
	}

	/*
	 * Use reduce() to find the longest string in a list.
	 */
	void m5() {
		List<String> list = Arrays.asList("java", "python", "reactjs", "AIML", "GoogleCloud");
		String logestString = list.stream().reduce((a, b) -> a.length() >= b.length() ? a : b).orElse("");
		System.out.println(logestString);
	}

	/*
	 * Convert an array to a stream and process it.
	 */
	void m6() {
		int arr[] = { 23, 67, 23, 78, 23, 67, 55, 90 };
		List<Integer> collect = Arrays.stream(arr).boxed().collect(Collectors.toList());
		System.out.println(collect);
	}

	/*
	 * Convert a list of objects to another list (DTO conversion) using streams.
	 */
	void m7() {

	}

	/*
	 * Convert map values to a list using stream.
	 */
	void m8() {
		Map<Integer, Integer> map = new HashMap<>();
		map.put(12, 12);
		map.put(23, 23);
		map.put(33, 33);
		map.put(53, 23);

		List<Integer> collect = map.entrySet().stream().map(Map.Entry::getValue).collect(Collectors.toList());
		System.out.println(collect);
	}

	/*
	 * Implement a custom functional interface and use lambda to execute it.
	 */

	void m10() {
		// public interface myInteface {

		// public void somtihng();
		// }
		/*
		 * public class Test main() myInterface in=()->{
		 * syso("This is lambda expresssion") } in.somthing();
		 */
	}

	/*
	 * Handle Optional without using isPresent() (only functional).
	 */
	void m11() {
		Employee employee = employees.stream().max(Comparator.comparing(Employee::getSalary)).get();
		System.out.println(employee.getName());
	}

	/*
	 * Create a stream from a file and count the number of lines.
	 */

	void countLines() {
		try {
			long lineCount = Files.lines(Paths.get("data.txt")).count();

			System.out.println("Total Lines: " + lineCount);

		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
	
}
