import java.util.Scanner;

public class Fabonici {
	int Input() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a number");
		int num =sc.nextInt();
		System.out.println("The Number is "+num);
		return num;
	}
	
	 void fabonici(int x)
	 {
		 int prev1=1;
		 int prev2=0;
		
		 int sum=0;
		 System.out.print(prev2+" "+prev1+" ");
		for(int i=0; i<x; i++)
		 {
			
		sum=prev1+prev2;
		System.out.print(sum+" ");
		prev2=prev1;
		prev1=sum;

		
		 }
		 //System.out.print();
		 //i++;
		 }
	 
	public static void main(String args[])
	{
		Fabonici obj= new Fabonici();
		int y=obj.Input();
		obj.fabonici(y);
	}

}
