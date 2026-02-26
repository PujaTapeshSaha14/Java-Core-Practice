package Collection;

import java.util.ArrayList;

public class arrayL {
	
	public static void main(String args[])
	{
		ArrayList<String> name = new ArrayList<String>();
		name.add("Puja");
		name.add("Nisha");
		name.add("Ayush");
		
		System.out.println(name);
		
		name.add(0, "Aman");
		
		name.add("Tapesh");
		System.out.println(name);
		name.add(1, "Rohit");
		System.out.println(name);
		//name.remove("Nisha");
		name.remove(2);
		System.out.println(name);
		name.set(2, "Mani");
		System.out.println(name);
		System.out.println(name.get(3));
		name.clear();
		System.out.println("ArrayList"+name);
		}
		
}
