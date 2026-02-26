package String;

public class removeJunkChar {

	public static void main(String[] args) {

		String str="Puja @#*955$$ YY";
		str=str.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(str);

	}

}
