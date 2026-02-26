/*
1 2 3 4 5 
 1 2 3 4 
  1 2 3 
   1 2 
    1 
 */
import java.util.Scanner;

public class Star_7 {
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
		 System.out.print(k+" ");
		 }
		 System.out.println();
		 i--;
		 }
	 }
	public static void main(String args[])
	{
		Star_7 obj= new Star_7();
		int y=obj.Input();
		obj.pattern(y);
	}
}
