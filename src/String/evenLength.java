package String;

import java.util.Scanner;

public class evenLength {
	String Input() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a String");
		String str =sc.nextLine();
		//System.out.println("The String is "+str);
		return str;
	}
	void evenLength(String x)
	{
		for(String word : x.split(" "))
		{
			if(word.length()%2==0)
				System.out.println(word);	
		}
	}
	public static void main(String args[])
	{
		evenLength obj= new evenLength();
		String y=obj.Input();
		obj.evenLength(y);
		//obj.pattern1(y);
	}
}
