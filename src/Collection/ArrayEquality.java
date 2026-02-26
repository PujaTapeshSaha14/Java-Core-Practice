package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayEquality {

	public static void main(String[] args) {
		
		int[] ar = {10, 2, 3, 4, 5, 6};
		
		int[] ar1 = {10, 2, 3, 4, 5, 6};
		
		System.out.println(Arrays.equals(ar,  ar1));
		
		List<Integer> l1 = new ArrayList<Integer>();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		l1.add(50);
		List<Integer> l2 = new ArrayList<Integer>();
		l2.add(10);
		l2.add(20);
		l2.add(30);
		l2.add(40);
		l2.add(50);
		//l1.toArray();
		//l2.toArray();
		System.out.println(l1.equals(l2));
		l1.clear();
		l2.clear();
		
	}

}
