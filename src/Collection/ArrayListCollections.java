package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListCollections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> l1= new ArrayList<String>();
		l1.add("Apple");
		l1.add("Orange");
		l1.add("Banana");
		l1.add("Grapes");
		
		System.out.println("First List......");
		System.out.println(l1);
		System.out.println("Sorted List......");
		Collections.sort(l1);
		System.out.println(l1);
		System.out.println("Shuffled List......");
		Collections.shuffle(l1);
		System.out.println(l1);
		System.out.println("Reversed List......");
		Collections.reverse(l1);
		System.out.println(l1);
		List<String> l2= new ArrayList<String>();
		l2.add("Blue");
		l2.add("Purple");
		l2.add("Red");
		l2.add("Green");
		
		System.out.println("Second List......");
		System.out.println(l2);
		System.out.println("Sorted List......");
		Collections.sort(l2);
		System.out.println(l2);
		System.out.println("Shuffled List......");
		Collections.shuffle(l2);
		System.out.println(l2);
		System.out.println("Reversed List......");
		Collections.reverse(l2);
		System.out.println(l2);
		System.out.println("Copied List......");
		Collections.copy(l2,l1);
		System.out.println(l2);
		Collections.swap(l2, 1, 3);
		System.out.println(l2);
		@SuppressWarnings("unchecked")
		ArrayList<String> newc1 = (ArrayList<String>) ((ArrayList<String>) l1).clone();
		System.out.println(newc1);
		newc1.clear();
		System.out.println(newc1);
		if(newc1.isEmpty()) {
			System.out.println("Its Empty");
		}
		else {
			System.out.println("Not Empty");
		}
	}

}
