package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class minAndMaxArray {
	public static void main(String args[])
	{
		int[] ar = {2, 6, 7, 8, 7, 2, 3, 19, 16, 12};
		List<Integer> aList = new ArrayList<>();
		//Arrays.sort(ar);
		int size=ar.length;
		//System.out.println(ar[0]);
		//System.out.println(ar[size-1]);
		
		for(int i =0; i<size; i++)
		{
			aList.add(ar[i]);
		}
		System.out.println(Collections.max(aList));
		System.out.println(Collections.min(aList));
	}

}
