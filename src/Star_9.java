/*
 * * * * * 
* * * * 
* * * 
* * 
* 
*/

import java.util.Scanner;

public class Star_9 {
	int Input() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a number");
		int num =sc.nextInt();
		System.out.println("The Number is "+num);
		return num;
	}
	
	 void pattern(int x)
	 {
		 int i=x;
		 while(i>0) {
		 for(int k=i; k>0; k--)
		 {
		 System.out.print("* ");	
		 }
		 i--;
		 System.out.println(); 
		 }
	 }
	public static void main(String args[])
	{
		Star_9 obj= new Star_9();
		int y=obj.Input();
		obj.pattern(y);
	}
}
