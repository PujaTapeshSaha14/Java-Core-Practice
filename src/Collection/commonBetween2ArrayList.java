package Collection;

import java.util.ArrayList;
import java.util.List;

public class commonBetween2ArrayList {
	public static void main(String args[])
	{
	List<String> name1 = new ArrayList<>();
	name1.add("Puja");
	name1.add("Nisha");
	name1.add("Ayush");
	name1.add("Tapesh");
	name1.add("Rohit");
	
	List<String> name2 = new ArrayList<>();
	name2.add("Puja");
	name2.add("Moon");
	name2.add("Ayush");
	name2.add("Manju");
	name2.add("Rohit");
	
	name1.retainAll(name2);
	System.out.println(name1);
	}
}
