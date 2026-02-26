package Collection;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class hashSetPrac {
	public static void main(String args[]) {
		HashSet<Integer> set = new HashSet<Integer>();
		set.add(10);
		set.add(50);
		set.add(90);
		set.add(30);
		set.add(10);
		for (int e : set) {
			System.out.println(e);
		}
		System.out.println("Size : " + set.size());
		System.out.println(set);
		System.out.println(set.size());
		System.out.println(set.contains(90));
		set.remove(10);
		System.out.println(set);
		// set.clear();
		System.out.println(set);
		if (set.isEmpty()) {
			System.out.println("Set is Empty");
		}
		HashSet<Integer> str1 = (HashSet<Integer>) set.clone();
		System.out.println(str1);
		Integer[] new_array = new Integer[set.size()];
		set.toArray(new_array);
		for (int e : new_array) {
			System.out.println(e);
		}
		Set<Integer> t_set = new TreeSet<Integer>(set);
		System.out.println(t_set);
		for (int e : t_set) {
			if (e > 7) {
				System.out.println(e);
			}
		}
		HashSet<Integer> set1 = new HashSet<Integer>();
		set1.add(1);
		set1.add(5);
		set1.add(90);
		set1.add(30);
		set1.add(46);
		set.retainAll(set1);
		System.out.println(set);
		set1.removeAll(set1);
		System.out.println(set1);

	}

}
