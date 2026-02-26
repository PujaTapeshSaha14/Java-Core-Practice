package streams;

import java.util.Arrays;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
	List<String> fruits = Arrays.asList("three apple", "two orange", "one sapota ", "one water melon", "two mango", "one banana");
	
	boolean result =fruits.stream().anyMatch(x-> {return x.startsWith("one");});
		
		 System.out.println(result);
		 
		 
	boolean result1 =fruits.stream().allMatch(x-> {return x.startsWith("one");});
			
		 System.out.println(result1);
		 
	
	boolean result2 =fruits.stream().noneMatch(x-> {return x.startsWith("one");});
			
		 System.out.println(result2);	 
	
		 
		 
	}

}
