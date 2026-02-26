package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class minMaxPrac {
	public static void main(String[] args) {
	List<Integer> numberList =  Arrays.asList(23, 45, 62, 87, 94, 13, 56, 22, 51, 12, 43);
	
	Optional<Integer> min= numberList.stream().min((v1, v2)-> { return v1.compareTo(v2);});
	
	System.out.println("Min : "+min.get());
	
Optional<Integer> max= numberList.stream().max((v1, v2)-> { return v1.compareTo(v2);});
	
	System.out.println("Max : "+max.get());
	
	Object [] ar = numberList.stream().toArray();
	
	for (Object i : ar) {
		System.out.println(i);
	}
}
}
