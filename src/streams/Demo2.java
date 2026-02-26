package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Demo2 {

	public static void main(String[] args) {
	List<String> names = Arrays.asList("puja", "ayush", "saha", "gupta", "dhanbad", "bangalore");
		
		Optional<String> ele = names.stream().findAny();
		System.out.println(ele.get());
		
		
		Optional<String> ele1 = names.stream().findFirst();
		System.out.println(ele1.get());

	}

}
