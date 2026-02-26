package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class arrayToList {
	public static void main(String args[])
	{
		String[] ar= {"India", "US", "Nepal", "Bhutan", "Africa"};
		List<String> list= new ArrayList<>();
		Arrays.sort(ar);
		
		for( String str : ar) {
			System.out.println(str);
		}
		list=Arrays.asList(ar);
		list.remove(2);
		System.out.println(list);
		
		
		
	}

}
