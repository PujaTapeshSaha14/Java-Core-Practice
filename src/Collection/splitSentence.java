package Collection;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class splitSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str= sc.nextLine();
		
		String[] st = str.split(" ");
		System.out.println(st.length);
		List<String> li = Arrays.asList(st);
		for(String s : li) {
			System.out.println(s);
			
		}

	}

}
