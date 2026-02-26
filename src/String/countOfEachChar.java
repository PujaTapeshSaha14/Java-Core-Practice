package String;

import java.util.HashMap;

public class countOfEachChar {


	public static void countNoOfChar(String name){
		
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		char[] ch= name.trim().replaceAll(" ", "").toCharArray();
		
		for( char c : ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}
			else {
				map.put(c,  1);
			}
		}
		
		
	System.out.println(map);	
		
		
		
	}
	
	public static void main(String[] args) {
		countNoOfChar("nisha saha");
	}
	
}
