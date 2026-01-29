package Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Convert a list of integers to a list of strings using Stream API.
		List<Integer>list=Arrays.asList(12,34,23,54,67,23,76,43);
		List<String> collect = list.stream().map(String::valueOf).collect(Collectors.toList());
		System.out.println(collect);
		
		//Convert a list of strings to uppercase.
		List<String>words=Arrays.asList("choclate10","29Biscuite","Chipes","Bhakarwadi");
		List<String> collect2 = words.stream().map(s->s.toUpperCase()).collect(Collectors.toList());
		System.out.println(collect2);
		
		//Filter even numbers from a list using streams.
		List<Integer>list1=Arrays.asList(12,34,23,54,67,23,76,43);
		List<Integer> list2 = list1.stream().filter(s->s%2==0).collect(Collectors.toList());
		
		//Find the first element from a list using Optional.
		Optional<Integer> first = list.stream().findFirst();
		
		//Count how many strings start with a particular letter.
		long count = words.stream().filter(s->s.toLowerCase().startsWith("c")).count();
		System.out.println(count);
		
		//Sort a list using Stream API.
		list.stream().sorted().collect(Collectors.toList());
		
		//Remove null values from a list using streams.
		words.stream().filter(s->!Objects.isNull(s)).collect(Collectors.toList());
		
		//Remove empty strings from a list using streams.
		words.stream().filter(s->!s.isEmpty()).collect(Collectors.toList());
		
		//Sort a list of strings alphabetically.
		words.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
		
		//Concatenate a list of strings using Stream API.
		List<Object> collect3 = Stream.concat(list.stream(), words.stream()).collect(Collectors.toList());
		System.out.println(collect3);
		
		//Check if all elements in a list are greater than 10.
		list.stream().filter(q->q>20).collect(Collectors.toList());
		
	
	}

}
