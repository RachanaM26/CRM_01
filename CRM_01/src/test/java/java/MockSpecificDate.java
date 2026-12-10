import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.testng.annotations.Test;

public class MockSpecificDate {
	@Test
	public String getRequiredDateYYYYDDMM(int days) {
		SimpleDateFormat sim= new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String ReqDate = sim.format(cal.getTime());
		return ReqDate;
	}

}
