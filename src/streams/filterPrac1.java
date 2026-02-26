package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class filterPrac1 {

	public static void main(String[] args) {
		List<String> word =  Arrays.asList("rat","cat",null,"hat",null);
		
		
		List<String>  notNullWords = word.stream().filter(w -> w!=null).collect(Collectors.toList());
		System.out.println(notNullWords);
		
		word.stream().filter(w -> w!=null).forEach(w->System.out.println(w));
	


	}

}
