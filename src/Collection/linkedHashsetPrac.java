package Collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class linkedHashsetPrac {
	public static void main(String args[])
	{
		Set<Integer> set = new LinkedHashSet<Integer>();
		set.add(10);
		set.add(50);
		set.add(90);
		set.add(30);
		set.add(10);
		
		
		System.out.println(set);
		System.out.println(set.size());
		System.out.println(set.contains(90));
		set.remove(90);
		System.out.println(set);
	}
}
