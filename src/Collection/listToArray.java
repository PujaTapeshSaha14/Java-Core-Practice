package Collection;

import java.util.ArrayList;
import java.util.List;

public class listToArray {

	public static void main(String args[])
	{
		List<String> country = new ArrayList<>();

		country.add("India");
		country.add("Japan");
		country.add("China");
		country.add("Singapore");

		/*String[] ar  = new String[country.size()];  //Approach 1

		for( int i=0; i<country.size(); i++) {
			ar[i]= country.get(i);
		}*/
		String[] ar = country.toArray(new String[0]); 
		
		for(String k : ar) {
			System.out.println(k);
		}
		
		
	}
}
