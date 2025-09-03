package utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class DateUtility {

	/*
	 * This method is for calculating the difference between two dates
	 */
	public static long calculateDifferenceBetweenDates(String date1, String date2) throws ParseException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date d1 = sdf.parse(date1.trim());
			Date d2 = sdf.parse(date2.trim());

			long diffInMillies = Math.abs(d1.getTime() - d2.getTime());
			return TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
		} catch (Exception e) {
			System.out.println("Error message: " + e.getMessage());
			return -1;
		}
	}
		
	/*
	 * This method is for converting days in Year, Months and Days
	 */
	public static void convertIntoYearMonthsAndDays(long days) {
		LocalDate start = LocalDate.now();
        LocalDate end = start.plusDays(days);

        Period diff = Period.between(start, end);

        System.out.println("Days converted into: " + diff.getYears() + " years, " +
                diff.getMonths() + " months, and " + diff.getDays() + " days.");
	
}
	
}
