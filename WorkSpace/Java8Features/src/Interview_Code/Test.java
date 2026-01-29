package Interview_Code;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
		
		//Convert a list of strings to uppercase using Stream API.
		String str="java is progamming langauge";
		String toUpperCase = Arrays.stream(str.split("\\s+")).map(s->s.toUpperCase()).collect(Collectors.joining(" "));
		System.out.println(toUpperCase);
		
	//	Filter even numbers from a list using streams.
		List<Integer>nums=Arrays.asList(25,30,12,52,4,8,96,78,41,20);
		System.out.println(nums.stream().filter(n->n%2==0).collect(Collectors.toList()));
		
		//Find the first element of a list using Optional.
		Optional<Integer> first = nums.stream().findFirst();
		if(first.isPresent()) {
			Integer firsetOne = first.get();
		}

		//Count how many strings start with a specific letter in a list.
		List<String>fruit=Arrays.asList("Apple", null,"Banana", "Avocado", "Apricot", "Berry", "almond",null,null);
		fruit.stream()
		.filter(s->s.toLowerCase().startsWith("a")).collect(Collectors.toList());
		
		//Sort a list using Stream API.-alfabaticals
		//Sort a list using Stream API.-no of length
		fruit.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
		fruit.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());


//Check if any string in a list matches a given condition.(string length > 5)
		Boolean flag=fruit.stream().anyMatch(s->s.length()>5);

//Remove null values from a list using streams.

		List<String> words = fruit.stream().filter(s->!Objects.isNull(s)).collect(Collectors.toList());
		System.out.println(words);
//Convert a list of integers to a list of strings.
		List<String> collect = nums.stream().map(s->s.toString()).collect(Collectors.toList());
	      nums.stream().map(Object::toString).collect(Collectors.toList());

//Find the sum of all numbers in a list using reduce().
	      Integer sum = nums.stream().reduce(0,(a,b) -> a+b);


	}
	
	
	
}
