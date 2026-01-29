package Interview_Code;

import java.util.Arrays;
import java.util.Comparator;

public class AshokIt {

	public static void main(String[] args) {
		//find the longest word
		String str="java programiing langauge is     Awesom.";
		
		String lonestWord = Arrays.stream(str.split("\\s+")).max(Comparator.comparing(String::length)).get();
		System.out.println(lonestWord);
		
	}
}
	