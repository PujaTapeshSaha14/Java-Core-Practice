package Collection;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class maxWordCount {
	
	
	public static List<String> wordWithFreq(String blog, int freq) {
		Map<String, Integer> wordCount= new HashMap<>();
		List<String> result = new ArrayList<>();
		String cleanedBlog= blog.replaceAll("^[a-zA-Z0-9\\s]", "").toLowerCase();
		String words[]=cleanedBlog.split("\\s+");
		
		for(String word : words) {
			wordCount.put(word, wordCount.getOrDefault(word, 0)+1);
		}
		for(Map.Entry<String, Integer> entry:wordCount.entrySet()) {		
		if(entry.getValue()==freq) {
			result.add(entry.getKey());
		}
		
		}
		System.out.println(result);
		return result;
		
		
		
	}
	
	
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the frequency");
		int freq= sc.nextInt();
		
		
		System.out.println(maxWordCount.wordWithFreq(" Java is great and Java is powerful. Java can be used for web, mobile, and enterprise apps.", freq));
		
	}
	
	

}
