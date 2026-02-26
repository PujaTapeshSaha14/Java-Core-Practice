package lambda;

import java.util.function.Function;

public class lambdaPrac_Function1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Function<Integer, Integer> f1 = n-> n*n;
		Function<Integer, Integer> f2 = n-> n+20;
		
		
		System.out.println(f1.andThen(f2).apply(2));
		System.out.println(f1.compose(f2).apply(5));

	}

}
