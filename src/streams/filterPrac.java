package streams;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class filterPrac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> numberList =  Arrays.asList(26, 45, 62, 87, 56, 22);
		List<Integer> evenNumberList = new ArrayList<Integer>();
		
		evenNumberList = numberList.stream().filter(n -> n%2==0).collect(Collectors.toList());
		System.out.println(evenNumberList);
		
		numberList.stream().filter(n -> n%2==0).forEach(n->System.out.println(n));
	}

}
