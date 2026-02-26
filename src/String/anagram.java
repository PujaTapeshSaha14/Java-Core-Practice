package String;

import java.util.Arrays;
import java.util.Scanner;

public class anagram {
	char[] stringFirstInput() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter 1st String");
		char[] str =sc.next().toCharArray();
		return str;
	}
	char[] stringSecondInput() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter 2nd String");
		char[] str1 =sc.next().toCharArray();
		return str1;
	}


	boolean anagram(char[] a, char[] b)
	{
		int n1=a.length;
		int n2=b.length;
		if (n1!=n2)
		{
			return false;
		}

		Arrays.sort(a);
		Arrays.sort(b);
		for( int i =0; i<n1; i++)
		{
			if(Character.toLowerCase(a[i])!=Character.toLowerCase(b[i]))
			{
				return false;
			}

		}
		return true;
	}
	public static void main(String args[])
	{
		anagram obj= new anagram();
		char[] y=obj.stringFirstInput();
		char[] z=obj.stringSecondInput();
		boolean q= obj.anagram(y, z);
		if(q)
			System.out.println("Anagram");
		else
			System.out.println("Not Anagram");	
	}
}
