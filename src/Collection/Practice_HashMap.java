package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Practice_HashMap {
	public static void calculateWordFrequency() {
		String str = "apple banana apple orange banana apple";
		String ar[] = str.split(" ");
		HashMap<String, Integer> m = new HashMap<>();
		for(String s : ar) {
			m.put(s, m.getOrDefault(s,0)+1);
		}
		
		System.out.println(m);
	}
	
	public static Character firstNonRepeatingCharacter(String str) {
		Character res = null;
		char ch[] = str.toCharArray();
		HashMap<Character, Integer> m = new HashMap<>();
		for( Character c : ch) {
			m.put(c, m.getOrDefault(c, 0)+1);
		}
		
		for(Character c : ch) {
			if(m.get(c)==1) {
				res = c;
				break;
			}
		}
		return res;
	}
	
	public static void msimatchList() {
		
		List<String> l1 = Arrays.asList("Puja", "Ayush", "Nisha", "Puja", "Moon", "Moon");
		List<String> l2 = Arrays.asList("Puja", "Rohit", "Nisha", "Rohit", "Gagan", "Ram");
		
		List<String> distinctL1 = l1.stream().distinct().collect(Collectors.toList());
		List<String> distinctL2 = l2.stream().distinct().collect(Collectors.toList());
		
		
		boolean flag =false;
		List<String> combinedList =new ArrayList<>();
		
		combinedList.addAll(distinctL1);
		combinedList.addAll(distinctL2);
		
		List<String> uniqueList = combinedList.stream().distinct().collect(Collectors.toList());
		System.out.println(uniqueList);
	}
	
	public static boolean checkAnagram() {
		String s1 = "goodness";
		String s2 = "godnesso";
		if(s1.length()!=s2.length()) {
			return false;
		}
		char ch1[] = s1.toCharArray();
		char ch2[] = s2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		String sortedS1 = new String(ch1);
		String sortedS2 = new String(ch2);
		
		if(sortedS1.equals(sortedS2)) {
			
			return true;
		}
		return false;
	}
	public static boolean validateParenthesis(String str) {
		Stack<Character> s = new Stack<>();
		for(int i =0; i< str.length(); i++) {
			char ch = str.charAt(i);
			if(ch=='(' || ch=='{' || ch=='[') {
				s.push(ch);
			}
			else if(ch==')' || ch=='}' || ch==']') {
				if(s.isEmpty()) {
					return false;
				}
				char top = s.pop();
				if(ch==')' && top!='(' || ch=='}' && top!='{' && ch==']' && top!='[') {
					return false;
				}
				}
			
		}
		return s.isEmpty();
		
		
	}
	public static List<List<String>> groupAnagram(){
		String str[] = {"teacher", "arms", "leet", "mars", "cheater"};
		if(str.length==0 || str==null) {
			return new ArrayList<>();
		}
		HashMap<String, List<String>> map = new HashMap<>();
		for(String s : str) {
			
			char[] ch = s.toCharArray();
			
			Arrays.sort(ch);
			
			String sortedStr = new String(ch);
			if(!map.containsKey(sortedStr)) {
				map.put(sortedStr, new ArrayList<>());
				
			}
		
			map.get(sortedStr).add(s);	
			
		}
				
		return new ArrayList<>(map.values());
		
	}
	public static void duplicateElement() {
		List<Integer> l=Arrays.asList(1, 2, 3, 4, 5, 1, 7, 2, 8, 4, 1, 3, 4);
		HashSet<Integer> seen = new HashSet<>();
		HashSet<Integer> duplicate = new HashSet<>();
		for(int i : l) {
			if(!seen.add(i)) {
				duplicate.add(i);
			}
		}
		System.out.println(duplicate);
		
	}
	public static void removeNull() {
		List<Integer> l=Arrays.asList(1, 2, 3, null, 4, 5, null, 6, 7, null);
		
		List<Integer> res= l.stream().filter(e-> e!=null).collect(Collectors.toList());
		System.out.println(res);
		
	}
	
	public static void sortByKey() {
		HashMap<Integer, String> m = new HashMap<>();
		m.put(3, "Puja");
		m.put(5, "Satish");
		m.put(7, "Ashish");
		m.put(2, "Nisha");
		TreeMap<Integer, String> tA = new TreeMap<>(m);
		TreeMap<Integer, String> tD = new TreeMap<>(Collections.reverseOrder());
		
		System.out.println(tA);
		tD.putAll(m);
		System.out.println(tD);
	}
	public static void sortByValue() {
		HashMap<Integer, String> m = new HashMap<>();
		m.put(3, "Puja");
		m.put(5, "Satish");
		m.put(7, "Ashish");
		m.put(2, "Nisha");
		
		Map<Integer, String> sMapA= m.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (e1, e2)-> e1, LinkedHashMap :: new));
		
		System.out.println(sMapA);
		
		Map<Integer, String> sMapD= m.entrySet().stream().sorted(Map.Entry.<Integer, String>comparingByValue().reversed()).collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (e1, e2)-> e1, LinkedHashMap :: new));
		
		System.out.println(sMapD);
		
	}
	
public static void insertionOfList() {
		
		List<String> l1 = new ArrayList<>(Arrays.asList("Puja", "Ayush", "Nisha", "Moon"));
		List<String> l2 = Arrays.asList("Puja", "Rohit", "Nisha", "Gagan", "Ram");
		
		l1.retainAll(l2);
		System.out.println(l1);
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		calculateWordFrequency();
		System.out.println(firstNonRepeatingCharacter("leetcode"));
		msimatchList();
		System.out.println(checkAnagram());
		System.out.println(validateParenthesis("{(])}"));
		for( List<String> l : groupAnagram() ) {
		System.out.println(l);
		}
		duplicateElement();
		removeNull();
		sortByKey();
		sortByValue();
		insertionOfList();
	}
}
