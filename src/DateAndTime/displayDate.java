package DateAndTime;


import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.TimeZone;

public class displayDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Date date = new Date();
		System.out.println("Normal Date : "+date);
		SimpleDateFormat s = new SimpleDateFormat("hh.mm aa");
		System.out.println("Date in AM/PM : "+s.format(date));
		
		LocalDateTime lDate = LocalDateTime.now();
		System.out.println(lDate.toString().split("T")[0]);
		

	}

}
