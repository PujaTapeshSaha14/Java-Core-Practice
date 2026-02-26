package String;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReadFromTxtFile {

	public static void main(String[] args) {
		try {

			FileReader fr = new FileReader("C:\\Users\\MT942UU\\EclipsePractice\\Read.txt");
			BufferedReader br= new BufferedReader(fr);

			String str;
			while((str=br.readLine())!= null)
			{
				//str=br.readLine();
				System.out.println(str);
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}



	}


}
