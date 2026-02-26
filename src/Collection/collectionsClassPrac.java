package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class collectionsClassPrac {
	public static void main(String args[])
	{
		List<String> name = new ArrayList<>();
		name.add("Puja");
		name.add("Nisha");
		name.add("Ayush");
		name.add("Tapesh");
		System.out.println(name);
		System.out.println("Value of maximum element from the collection: "+ Collections.max(name)); 
		Collections.sort(name);
		System.out.println(name);
		Collections.sort(name, Comparator.reverseOrder());
		System.out.println(name);
		System.out.println("Value of minimum element from the collection: "+ Collections.min(name));
		Collections.shuffle(name);
		System.out.println(name);
    }  
	
}
