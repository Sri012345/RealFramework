package Generic_utilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaFile {

	public static int getRandomNumber() {
		Random random = new Random();
		int randomcount = random.nextInt(3000);
		return randomcount;

	}

	public String getCurrentDate() {
		Date date = new Date();
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		String CurrentDate = simple.format(date);
		return CurrentDate;
	}

	public String getExpectedDate() {
		Date date = new Date();
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		simple.format(date);
		Calendar cal = simple.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 30);
		String expectedDate = simple.format(cal.getTime());
		return expectedDate;

	}

	public char randomAlphabets() {
		char letter;
		Random rand = new Random();
		if (rand.nextBoolean()) {
			letter = (char) ('a' + rand.nextInt(26));
		} else {
			letter = (char) ('A' + rand.nextInt(26));
		}
		return letter;
	}

}
