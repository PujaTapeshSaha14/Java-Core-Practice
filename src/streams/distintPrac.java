package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class distintPrac {

	public static void main(String[] args) {
		List<Integer> numberList =  Arrays.asList(26, 45, 62, 87, 26, 62, 56, 22, 56, 12);
		
		long count=numberList.stream().distinct().count();
		System.out.println(count);
		
		List<Integer>result = numberList.stream().distinct().collect(Collectors.toList());
		System.out.println(result);
		numberList.stream().distinct().forEach(x-> System.out.println(x));
		
		
		List<Integer> result1 = numberList.stream().limit(4).collect(Collectors.toList());
		System.out.println(result1);
		
		
		
		

	}

}
