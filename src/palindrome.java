import java.util.Scanner;

import String.RevStr;

public class palindrome {
	String Input() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a String");
		String str =sc.nextLine();
		//System.out.println("The String is "+str);
		return str;
	}
	void palindrome(String x)
	{
		String rev="";
		for(int i =x.length()-1; i>=0; i--)
		{
			rev=rev+x.charAt(i);	
			
		}
		System.out.println("Reverse - "+rev);
		if (x.equalsIgnoreCase(rev))
		{
			System.out.println("Yes Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		}
	}
	public static void main(String args[])
	{
		palindrome obj= new palindrome();
		String y=obj.Input();
		obj.palindrome(y);
		
	}
}
