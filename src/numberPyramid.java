
public class numberPyramid {

	public static void main(String[] args) {
		
		int row = 4;
		int num=1;
		for(int i =1; i<=row; i++) {
			for(int space=i; space<=row; space++) {
				System.out.print(" ");
		}
		for(int j =1; j<=i ; j++) {
			System.out.print(num+" ");
			num++;
		}
		System.out.println();
		}
				
	}

}
