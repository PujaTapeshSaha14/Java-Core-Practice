package streams;

import java.util.Arrays;
import java.util.List;

public class countPrac {

	public static void main(String[] args) {
		List<Integer> numberList =  Arrays.asList(23, 45, 62, 87, 94, 13, 56, 22, 51, 12, 43);
		
		long count = numberList.stream().filter(x-> x%2==0).count();
		
		System.out.println(count);

	}

}
