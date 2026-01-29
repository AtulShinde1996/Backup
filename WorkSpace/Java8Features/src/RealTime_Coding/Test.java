package RealTime_Coding;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employeeList = new ArrayList<Employee>();

		employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
		employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
		employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
		employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
		employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
		employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
		employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
		employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
		employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
		employeeList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
		employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
		employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
		employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
		employeeList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
		employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
		employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
		employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));

	}

	// How many male and female employees are there in the organization?
	static void m1(List<Employee> list) {
		Map<String, Long> collect = list.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		collect.forEach((k, v) -> {
			System.out.println(k + ":" + v);
		});
	}

	// Print the name of all departments in the organization?
	static void m2(List<Employee> list) {
		List<String> dipList = list.stream().map(Employee::getDepartment).distinct().collect(Collectors.toList());
		System.out.println(dipList);
	}

	// What is the average age of male and female employees?
	static void m3(List<Employee> list) {
		Map<String, Double> avgAge = list.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge)));
		System.out.println(avgAge);
	}

	// Get the details of highest paid employee in the organization?
	static void m4(List<Employee> list) {
		Employee emp = list.stream().max(Comparator.comparing(Employee::getSalary)).get();
		System.out.println(emp.getName());
	}
	// Get the names of all employees who have joined after 2015?

	static void m5(List<Employee> list) {
		List<String> list2 = list.stream().filter(s -> s.getYearOfJoining() > 2015).map(Employee::getName)
				.collect(Collectors.toList());
		System.out.println(list2);
	}

	// Count the number of employees in each department?
	static void m6(List<Employee> list) {
		list.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
	}

	// What is the average salary of each department?
	static void averageSalaey(List<Employee> list) {
		Map<String, Double> avgSalary = list.stream().collect(
				Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
	}

	// Get the details of youngest male employee in the product development
	// department?
	static void youngestMale(List<Employee> list) {
		Employee employee = list.stream()
				.filter(s -> s.getDepartment().equals("product development") && s.getGender().equals("male"))
				.min(Comparator.comparing(Employee::getAge)).get();
		System.out.println(employee.getName());
	}

	// Who has the most working experience in the organization?
	static void mostWorking(List<Employee> list) {
		Employee employee = list.stream().min(Comparator.comparing(Employee::getYearOfJoining)).get();
		System.out.println(employee.getName());
	}

	// How many male and female employees are there in the sales and marketing team?
	static void m7(List<Employee> list) {
		list.stream().filter(s -> s.getDepartment().equals("sales and marketing"))
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
	}

	// What is the average salary of male and female employees?
	static void m9(List<Employee> list) {
		list.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
	}

	// List down the names of all employees in each department?
	static void all(List<Employee> list) {
		Map<String, List<Employee>> collect = list.stream().collect(Collectors.groupingBy(Employee::getDepartment));
		collect.forEach((k, v) -> {
			v.forEach(s -> System.out.println(s.getName()));
		});
	}

	// What is the average salary and total salary of the whole organization?
	static void avg(List<Employee> list) {
		DoubleSummaryStatistics collect = list.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
		System.out.println(collect.getAverage());
		System.out.println(collect.getSum());
	}

	// Separate the employees who are younger or equal to 25 years from those
	// employees who are older than 25 years.

	static void m10(List<Employee> list) {
		Map<Boolean, List<Employee>> collect = list.stream().collect(Collectors.partitioningBy(s -> s.getAge() >= 25));
		List<Employee> list2 = collect.get(true);
		System.out.println("25 or yenger" + list2);
	}

	//

}
