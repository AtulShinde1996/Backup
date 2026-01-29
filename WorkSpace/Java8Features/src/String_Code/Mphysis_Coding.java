package String_Code;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Mphysis_Coding {

	public static void main(String[] args) {
		String str="Ja@12va@programmin12@ing";
		occurance(str);
	}
	
	static void occurance(String str) {
		Map<String, Long>map=Arrays.stream(str.split(""))
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		map.forEach((k,v)->{
			System.out.println(k+":"+v);
		});
		System.out.println("=================");
		//using Traditional 
		Map<Character,Integer> result=new LinkedHashMap<>();
		
		char[] arr = str.toCharArray();
		for(int i=0 ;i<arr.length;i++) {
			char ch=arr[i];
			if(result.containsKey(ch)) {
				result.put(ch, result.get(ch)+1);
			}else {
				result.put(ch, 1);
			}
		}
		result.forEach((k,v)->{
			System.out.println(k+":"+v);
		});
		System.out.println("==========================");
		
		//using compute Mathod
		Map<String,Integer> occ=new LinkedHashMap<>();
		
		String[] arr1 = str.split("");
		
		for(int i=0;i<arr1.length;i++) {
			
			if(occ.containsKey(arr[i])) {
				occ.compute(arr1[i], (k,v)-> (v==null) ? 1 :++v);
			}
		}
		occ.forEach((k,v)->{
			System.out.println(k+":"+v);
		});
	}
}
