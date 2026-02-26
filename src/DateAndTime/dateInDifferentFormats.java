package DateAndTime;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class dateInDifferentFormats {

	public static void main(String[] args) {
		Date date = new Date();
		LocalDateTime Ldate = LocalDateTime.now();
		System.out.println("Normal Date : "+Ldate);
		DateTimeFormatter d = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Formatted Date : "+d.format(Ldate));
		
		SimpleDateFormat s = new SimpleDateFormat("EEEE, dd MMM yyyy");
		System.out.println("Formatted Date1 : "+s.format(date));
		

	}

}
