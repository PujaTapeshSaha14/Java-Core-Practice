package String;

public class separateAlphabets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int digitCount=0; 
		int letterCount=0;
		int specialCount=0;
		String str = "1289dhjkl@#$%uop34";
		for(char ch : str.toCharArray()) {
			if(Character.isDigit(ch)) {
				digitCount++;
			}
			else if(Character.isLetter(ch)) {
				letterCount++;
			}
			else {
				specialCount++;
			}
		}
		System.out.println("Digit : "+digitCount);
		System.out.println("Letter : "+letterCount);
		System.out.println("Special Character : "+specialCount);
		

	}

}
