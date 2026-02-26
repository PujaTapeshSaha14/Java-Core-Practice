package String;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class WriteToTxtFile {


	public static void main(String[] args) {
		try {

			FileWriter fw = new FileWriter("C:\\Users\\MT942UU\\EclipsePractice\\Write.txt");
			BufferedWriter bw= new BufferedWriter(fw);
			bw.write("Puja");
			bw.write(" Saha");
			bw.close();
		}

		catch(Exception e) {
			System.out.println(e.getMessage());
		}


	}

}
