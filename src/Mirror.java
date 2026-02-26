/*
* * * * * 
 * * * * 
  * * * 
   * * 
    * 
    * 
   * * 
  * * * 
 * * * * 
* * * * * 
 */



import java.util.Scanner;

public class Mirror {
	int Input() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a number");
		int num =sc.nextInt();
		System.out.println("The Number is "+num);
		return num;
	}
	void pattern1(int x)
	 {
		 int i=1;
		 while(i<=x)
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
		 i++;
		 }
	 }
	 void pattern2(int x)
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
		Mirror obj= new Mirror();
		int y=obj.Input();
		obj.pattern2(y);
		obj.pattern1(y);
	}
}
