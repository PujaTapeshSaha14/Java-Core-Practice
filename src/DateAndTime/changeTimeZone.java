package DateAndTime;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.TimeZone;

public class changeTimeZone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

		
				
				Date date = new Date();
				System.out.println("Normal Date : "+date);
				SimpleDateFormat s = new SimpleDateFormat("dd-MM-yyyy hh.mm.ss aa");
				System.out.println("Date in AM/PM : "+s.format(date));
				
				
				s.setTimeZone(TimeZone.getTimeZone("GMT"));
				System.out.println(s.format(date));


	}

}
