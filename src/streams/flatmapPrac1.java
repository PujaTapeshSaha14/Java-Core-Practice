package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class flatmapPrac1 {

	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("KLRahul", "Hardik", "Virat");
		List<String> l2 = Arrays.asList("Sachin", "Sourav", "Dhoni");
		List<String> l3 = Arrays.asList("Subhman", "Bumrah", "Dravid");
		
		List<List<String>> comList = Arrays.asList(l1, l2, l3);
		List<String>allPlayers=comList.stream().flatMap(x-> x.stream()).collect(Collectors.toList());
		System.out.println(allPlayers);
		
		comList.stream().flatMap(x-> x.stream()).forEach(y-> System.out.println(y));
		
		List<String>result = comList.stream().flatMap(x-> x.stream().filter(n->n.length()>6)).collect(Collectors.toList());
		System.out.println(result);
	}

}
