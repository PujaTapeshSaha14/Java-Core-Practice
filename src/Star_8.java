/*
* * * * * 
 * * * * 
  * * * 
   * * 
    * 
 */
import java.util.Scanner;

public class Star_8 {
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
		 while(i>0)
		 {
		 for(int j=x-i; j>0; j--)
		 {
			 System.out.print(" ");
			 
		 }
		 for(int k=1; k<=i; k++)
		 {
		 System.out.print("* ");
		 }
		 System.out.println();
		 i--;
		 }
	 }
	public static void main(String args[])
	{
		Star_8 obj= new Star_8();
		int y=obj.Input();
		obj.pattern(y);
	}
}
