package String;

import java.util.Scanner;

public class stringInsideString {
	String stringOriginalInput() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter original String");
		String str =sc.nextLine();
		return str;
	}
	String stringNewInput() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter new String");
		String str1 =sc.nextLine();
		return str1;
	}
	int numInput() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a index");
		int num =sc.nextInt();
		return num;
	}
	void stringInsideString(String old, String b, int a)
	{
		String newStr="";
		for(int i=0; i<old.length(); i++) {
			newStr=newStr+old.charAt(i);
			if(i==a)
			{
				newStr=	newStr+ b;
			}
		}
		System.out.println(newStr);
	}
	public static void main(String args[])
	{
		stringInsideString obj= new stringInsideString();
		String y=obj.stringOriginalInput();
		String z=obj.stringNewInput();
		int j =obj.numInput();
		obj.stringInsideString(y, z, j);
		
	}
}
