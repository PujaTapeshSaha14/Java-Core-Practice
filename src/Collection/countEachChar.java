package Collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class countEachChar {
	public static void main(String args[])
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
		String str= sc.next();
		String str1= str.toLowerCase();
		//String str2= str1.replaceAll("\\s+", "");  
		char[] ch= str1.toCharArray();
		
		HashMap<Character, Integer> map= new HashMap<Character, Integer>();
		for(char c : ch)
		{
			
			if(!map.containsKey(c)) {
				map.put(c, 1);
			}
			else {
				map.put(c, map.get(c)+1);
		}
	}
		
		for(Map.Entry<Character, Integer> e: map.entrySet())
		{
			System.out.println(e);
			//System.out.println(e.getKey() + e.getValue());
		}
	}

	
}
