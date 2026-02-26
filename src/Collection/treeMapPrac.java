package Collection;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class treeMapPrac {
	public static void main(String args[])
	{
		Map<String, Integer> map=new TreeMap<>();
		
		map.put("One", 10);
		map.put("Two", 20);
		map.put("Three", 30);
		map.put("Four", 40);
		System.out.println(map);
		map.putIfAbsent("Two", 2);
		
		System.out.println(map);
		System.out.println(map.containsKey("One"));
		System.out.println(map.containsValue(30));
		
		for(Map.Entry<String, Integer> e : map.entrySet()) {
			
			System.out.println(e);
			System.out.println(e.getKey());
			System.out.println(e.getValue());
		}
	
		map.remove("Two");
		System.out.println(map);
	}
	
}
