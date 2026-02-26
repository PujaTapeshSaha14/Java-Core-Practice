package Collection;

import java.util.ArrayList;

public class ArrayDuplicate {

	public static void main(String args[])
	{
		int[] ar = {2, 6, 7, 8, 7, 2, 3, 9, 6, 2};

		ArrayList<Integer> aList = new ArrayList<Integer>();
		ArrayList<Integer> duplicate = new ArrayList<Integer>();
		for(int i =0; i<ar.length; i++)
		{
			if(aList.contains(ar[i]))
			{
				if(!duplicate.contains(ar[i])){
					duplicate.add(ar[i]);
				}
			}
			else {
				aList.add(ar[i]);
			}
		}
		System.out.println("Duplicates");
		for( int j : duplicate)
		{
			System.out.println(j);
		}
	}

}
