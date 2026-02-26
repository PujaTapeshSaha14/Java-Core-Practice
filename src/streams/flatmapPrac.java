package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class flatmapPrac {

	public static void main(String[] args) {
		List<Integer> l1 = Arrays.asList(3, 6, 9, 12);
		List<Integer> l2 = Arrays.asList(5, 10, 15, 20);
		List<Integer> l3 = Arrays.asList(4, 8, 12, 16);
		
		List<List<Integer>> comList = Arrays.asList(l1, l2, l3);
		
		comList.stream().flatMap(l-> l.stream()).forEach(x->System.out.println(x));
		
		List<Integer> result= comList.stream().flatMap(l-> l.stream()).collect(Collectors.toList());
		System.out.print(result);
	}

}
