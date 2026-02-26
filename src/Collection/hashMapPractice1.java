package Collection;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class hashMapPractice1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer, String> hmap = new HashMap<Integer, String>();
		hmap.put(1, "Red");
		hmap.put(2, "Blue");
		hmap.put(3, "Green");
		hmap.put(4, "Yellow");
		hmap.put(5, "Purple");
		hmap.put(6, "Black");
		hmap.put(7, "White");
		
		System.out.println(hmap);
		System.out.println(hmap.size());
		HashMap<Integer, String> hmap1 = new HashMap<Integer, String>();
		hmap1.putAll(hmap);
		System.out.println(hmap1);
		hmap1.clear();
		System.out.println(hmap1);
		if (hmap1.isEmpty()) {
			System.out.println("Empty");
		}
		HashMap<Integer, String> hmap2=(HashMap<Integer, String>) hmap.clone();
		System.out.println(hmap2);
		System.out.println(hmap.containsKey(3));
		System.out.println(hmap.containsValue("Purple"));
		System.out.println(hmap.get(4));
		for(Map.Entry<Integer, String> e : hmap.entrySet()) {
			System.out.println(e);
			System.out.println(e.getKey());
			System.out.println(e.getValue());
		}
		//Set set = hmap.entrySet();
		System.out.println(hmap.entrySet());
		//Set set1 = hmap.keySet();
		//System.out.println(set1);
		System.out.println(hmap.keySet());
		System.out.println(hmap.values());
	}

}
