package streams;

import java.util.Arrays;
import java.util.List;

public class mapPrac1 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("puja", "ayush", "saha", "gupta", "dhanbad", "bangalore");
		
		names.stream().map(n-> n.length()).forEach(n-> System.out.println(n));
	}

}
