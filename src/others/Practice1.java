package others;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Practice1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] ar = {1, 3, 3, 4, 5, 6, 6, 7, 8, 9, 9};
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an Element to Search");
		int element= sc.nextInt();
		List<Integer> l1= new ArrayList<Integer>();
		for(int i=0; i< ar.length; i++) {
			if(element==ar[i]) {
				l1.add(i);
			}			
		}
		if(l1.isEmpty()) {
			l1.forEach(null);
			System.out.println("Element Not Found");
		}
		else {
			System.out.println(l1);
		}
	}

}
