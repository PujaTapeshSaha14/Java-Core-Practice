package String;

public class removeDupliChar {
	
	public static void removeDuplicateChar(String name) {
		
		System.out.println("Before: "+name);
		String newStr="";
		char[] ar=name.toCharArray();
		for(char c : ar)
		{
			if(newStr.lastIndexOf(c)==-1)
			{
				newStr=newStr+c;
			}
		}
		System.out.println("After: "+newStr.toString());

	}

	public static void main(String[] args) {

		removeDuplicateChar("PuujjapSahSah");
	}

}
