/*
* 
* * 
* * * 
* * * * 
* * * * * 
 */


import java.util.Scanner;
public class Star_2 {

int Input() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a number");
		int num =sc.nextInt();
		System.out.println("The Number is "+num);
		return num;
	}
	
	 void pattern(int x)
	 {
		 int i=1;
		 while(i<=x)
		 {
		 for(int j=1; j<=i; j++)
		 {
			 System.out.print("* ");
			 
		 }
		 System.out.println();
		 i++;
		 }
	 }
	public static void main(String args[])
	{
		Star_2 obj= new Star_2();
		int y=obj.Input();
		obj.pattern(y);
	}

}
