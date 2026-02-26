/*
1
12
123
1234
12345
*/




import java.util.Scanner;

public class Star_1 {
	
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
			 System.out.print(j+" ");
			 
		 }
		 System.out.println();
		 i++;
		 }
	 }
	public static void main(String args[])
	{
		Star_1 obj= new Star_1();
		int y=obj.Input();
		obj.pattern(y);
	}


}

