package Collection;

import java.util.ArrayList;

public class arrayListPrac {
	public static void main(String args[])
	{
		ArrayList<String> name = new ArrayList<String>();
		name.add("ABCD");
		name.add("1234");
		name.add("PQRS");
		name.add("1234");
		name.add("LMNO");
		name.add("1234");
		name.add("LMNO");
		name.add("1234");
		        
		System.out.println(name);
		
		System.out.println(name.lastIndexOf("1234"));
		int i = name.lastIndexOf("1234");
		name.remove(i);
		System.out.println(name);
		}
}
