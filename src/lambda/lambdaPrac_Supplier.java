
package lambda;

import java.util.Date;
import java.util.function.Supplier;

public class lambdaPrac_Supplier {
	public static void main(String[] args)
	{
		Supplier<Date> s= ()->new Date();
		System.out.print(s.get());
	}
}
