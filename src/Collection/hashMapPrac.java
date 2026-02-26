package Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class hashMapPrac {
	public static void main(String args[])
	{
		Map<String, Integer> map=new HashMap<>();
		
		map.put("One", 10);
		map.put("Two", 20);
		map.put("Three", 30);
		map.put("Four", 40);
		System.out.println(map);
		System.out.println(map.size());
		map.putIfAbsent("Two", 2);
		
		System.out.println(map);
		//System.out.println(map.entrySet());
		System.out.println(map.containsKey("One"));
		System.out.println(map.containsValue(30));
		System.out.println(map.get("Four"));
		
		for(Map.Entry<String, Integer> e : map.entrySet()) {
			
			System.out.println(e);
			System.out.println(e.getKey());
			System.out.println(e.getValue());
		}
		
		Set s = map.entrySet();
		Iterator it = s.iterator();
		while(it.hasNext())
		{
			Map.Entry<String, Integer> e =(Entry<String, Integer>) it.next();
			System.out.println(e);
			System.out.println(e.getKey());
			System.out.println(e.getValue());
		}
		map.remove("Two");
		System.out.println(map);
		

		for(String k : map.keySet() ) {
			System.out.println(k+" " + map.get(k));
		}
	}
	
}
