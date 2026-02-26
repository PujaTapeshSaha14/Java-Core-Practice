package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class mapPrac {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("puja", "ayush", "saha", "gupta");
		
		List<String> namesInUpperCase= names.stream().map(n-> n.toUpperCase()).collect(Collectors.toList());
		System.out.println(namesInUpperCase);
		
		
		names.stream().map(n-> n.toUpperCase()).forEach(n-> System.out.println(n));
		
		
	}
}
