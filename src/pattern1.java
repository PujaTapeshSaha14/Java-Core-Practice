
public class pattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

String str="Saha Puja Saha";
StringBuilder sb = new StringBuilder(str);

		sb.append(" Rocks");
		System.out.println(sb);
		sb.insert(4, " Tapesh");
		System.out.println(sb);
		sb.delete(21, sb.length());
		System.out.println(sb);
		int index = sb.indexOf("Saha");
		System.out.println(index);
		int Lindex = sb.lastIndexOf("Saha");
		System.out.println(Lindex);
		int hc = sb.hashCode();
		System.out.println(hc);
		sb.setCharAt(2, 'r');
		System.out.println(sb);
		
		System.out.println(sb.substring(4, 11));
	}

}
