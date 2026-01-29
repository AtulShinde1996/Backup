package String_Code;

import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class Demo {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("Apple", "Book", "Ambrela", "Dog");
		findindLetters(words);
		List<Integer>numbers=Arrays.asList(20,63,45,78,20,36,52,01,24,52,96);
		findFrist(numbers);
		sumOfAllNumber(numbers);
		maxAndMin(numbers);

	}

	static void findindLetters(List<String> list) {
		Long count = list.stream().filter(s -> s.startsWith("A")).count();
		System.out.println(count);
	}

	static void findFrist(List<Integer> list) {
		Integer orElse = list.stream().filter(num-> num>50).findFirst().orElse(null);
		System.out.println(orElse);
	}
	
	static void sumOfAllNumber(List<Integer>list) {
		Integer sum = list.stream().collect(Collectors.summingInt(Integer::valueOf));
		System.out.println(sum);
	}
	
	static void maxAndMin(List<Integer>list) {
		IntSummaryStatistics stat=list.stream().collect(Collectors.summarizingInt(Integer::valueOf));
		System.out.println("max"+stat.getMax());
		System.out.println("min:-"+stat.getMin());
	}
	static void lengthOfWord(List<String>list) {
		List<String> collect = list.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
		System.out.println(collect);
	}
	
	
}
