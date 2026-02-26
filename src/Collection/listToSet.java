package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class listToSet {
	public static void main(String[] args) {
		ArrayList<String> l1= new ArrayList<String>();
		l1.add("Apple");
		l1.add("Orange");
		l1.add("Banana");
		l1.add("Grapes");
		l1.add("Strawberry");
		l1.add("Banana");
		l1.add("Grapes");
		System.out.println("Index of Banana : "+l1.lastIndexOf("Banana"));
		System.out.println("Grapes Present or not  : "+l1.contains("Grapes"));
		l1.set(0, "Lichi");
		System.out.println("Size of List : "+l1.size());
		System.out.println("Elements before conversion : ");
		System.out.println(l1);
		l1.add(3, "Mango");
		l1.add(3, "Water Melon");
		System.out.println(l1);
		l1.remove(2);
		System.out.println(l1);
		l1.remove("Grapes");
		System.out.println(l1);
		HashSet<String> s1= new HashSet<String>(l1);
		System.out.println("Size of Set : "+s1.size());
		System.out.println("Elements after conversion to Set: ");
		System.out.println(s1);
		System.out.println(l1.subList(1, 4));
		l1.clear();
		l1.addAll(s1);
		System.out.println(l1);
		String[] ar= l1.toArray(new String[0]);
		System.out.println("Elements after conversion to Array : ");
		for( String e : ar) {
			System.out.println(e);
		}
		List<String> l2= new ArrayList<String>();
		l2=Arrays.asList(ar);
		System.out.println(l2);
		l1.removeAll(l1);
		System.out.println(l1);
		System.out.println("Index of Water Melon : "+l2.indexOf("Water Melon"));
	}
}
