package Collection;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class linkedListPrac {
	

	
		public static void main(String args[])
		{
			List<String> name = new LinkedList<>();
			name.add("Puja");
			name.add("Nisha");
			name.add("Ayush");
			
			System.out.println(name);
			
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
			//name.clear();
			//System.out.println("ArrayList"+name);
			System.out.println(name.contains("Mani"));
			System.out.println(name.size());
			System.out.println(name.indexOf("Mani"));
			//List <String> newList = new ArrayList<>();
			//List newList =Collections.sort(name);
			for (int i =0; i<name.size(); i++)
			{
			System.out.println(name.get(i));
			}
			for(String str : name)
			{
				System.out.println(str);
				
			}
			Iterator<String> it = name.iterator();
			while(it.hasNext()) {
				System.out.println(it.next());
			}
		
		Collections.sort(name);
		System.out.println(name);
		Collections.sort(name, Collections.reverseOrder());
		System.out.println(name);	
	}

}
