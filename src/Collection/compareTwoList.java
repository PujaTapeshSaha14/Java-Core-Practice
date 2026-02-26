package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class compareTwoList {
	public static void main(String[] args) {
		List<String> l1= new ArrayList<String>();
		l1.add("Apple");
		l1.add("Orange");
		l1.add("Banana");
		l1.add("Grapes");
		System.out.println("First List......");
		System.out.println(l1);
		List<String> l2= new ArrayList<String>();
		l2.add("Blue");
		l2.add("Purple");
		l2.add("Red");
		l2.add("Orange");
		
		System.out.println("Second List......");
		System.out.println(l2);
		List<String> l3= new ArrayList<String>();
		for (String e : l1)
		{
			if(l2.contains(e)) {
				l3.add(e);
			}
		}
		System.out.println("Common Element/s......");
		System.out.println(l3);
		System.out.println("Joined Arrays......");
		List<String> l4= new ArrayList<String>();
		l4.addAll(l1);
		l4.addAll(l2);
		System.out.println(l4);
		System.out.println("Sublist of L4......");
		List<String> sublist=l4.subList(1, 3);
		System.out.println(sublist);
		System.out.println(l4.get(4));
		l4.set(2, "Strawberry");
		System.out.println(l4);
		if(l4.contains("Red")) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
	}
		
}
