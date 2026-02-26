package Collection;

import java.util.ArrayList;


public class decreaseIncreaseListSize {
	public static void main(String[] args) {
		ArrayList<String> l1= new ArrayList<String>(3);
		System.out.println("Size : "+l1.size());
		l1.ensureCapacity(20); 
		l1.add("Apple");
		l1.add("Orange");
		l1.add("Banana");
		l1.add("Grapes");
		l1.add("Strawberry");
		System.out.println("Size : "+l1.size());
		l1.trimToSize();
		System.out.println("Size : "+l1.size());
		
	}
}
