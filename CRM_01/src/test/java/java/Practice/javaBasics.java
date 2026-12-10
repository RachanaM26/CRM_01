package Practice;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.testng.Reporter;

public class javaBasics {
	
	public static void main(String[] args) {
		
		//using date class get complete date and time
		Date dateobj= new Date();
		SimpleDateFormat sim= new SimpleDateFormat("yyyy-mm-dd");
		String actDate= sim.format(dateobj);
		Reporter.log(actDate);
		//calender class gives complete calender
		Calendar cal= sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);//add() specify 
		String dateRequires= sim.format(cal.getTime());//hoe many days b4 want 
		System.out.println(dateRequires);
	}
}




















































