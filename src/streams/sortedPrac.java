package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class sortedPrac {

	public static void main(String[] args) {
		List<Integer> numberList =  Arrays.asList(23, 45, 62, 87, 94, 13, 56, 22, 51, 12, 43);
		System.out.println("Ascending Order------");
		numberList.stream().sorted().forEach(x-> System.out.println(x));
		System.out.println("Descending Order------");
		numberList.stream().sorted(Comparator.reverseOrder()).forEach(x-> System.out.println(x));
		
		List<String> names = Arrays.asList("puja", "ayush", "saha", "gupta", "dhanbad", "bangalore");
		System.out.println("Ascending Order------");
		names.stream().map(x-> x.toUpperCase()).sorted().forEach(x-> System.out.println(x));
		System.out.println("Descending Order------");
		names.stream().map(x-> x.toUpperCase()).sorted(Comparator.reverseOrder()).forEach(x-> System.out.println(x));
		
	}

}
