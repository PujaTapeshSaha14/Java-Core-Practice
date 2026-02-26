package String;

import java.util.Scanner;

public class RevStr {
	String Input() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a String");
		String str =sc.nextLine();
		//System.out.println("The String is "+str);
		return str;
	}
	void reverse(String x)
	{
		String rev="";
		for(int i =x.length()-1; i>=0; i--)
		{
			rev=rev+x.charAt(i);	
			
		}
		System.out.println(rev);
	}
	public static void main(String args[])
	{
		RevStr obj= new RevStr();
		String y=obj.Input();
		obj.reverse(y);
		//obj.pattern1(y);
	}
}
