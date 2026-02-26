package lambda;

import java.util.function.Predicate;

public class lambdaPrac_Predicate1 {

	public static void main(String[] args) {
		
		
		Predicate<Integer> p1= n->n>50;
		Predicate<Integer> p2= n->n%2==0;
		
		int[] ar= {5, 80, 24, 67, 82, 28, 59, 48, 22, 90, 36};
		
		for ( int i : ar) {
			
			System.out.println(p1.and(p2).test(i));
			System.out.println(p1.negate().test(i));
			System.out.println(p1.or(p2).test(i));
			System.out.println("-----------");
		}

	}

}
