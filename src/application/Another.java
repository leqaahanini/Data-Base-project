package application;

import java.util.*;

public class Another {

	public static void main(String[] args) {
       System.out.println(isAvailable("2025-7-1"));
	}
	public static boolean isAvailable(String date) {
	    if (date == null || date.trim().isEmpty()) {
	        return false;
	    }

	    try {
	        String[] part = date.split("\\-");
	        if (part.length != 3) {
	            return false;
	        }

	        int year = Integer.parseInt(part[0].trim());
	        int month = Integer.parseInt(part[1].trim()) - 1; // Months are zero-based in Calendar
	        int day = Integer.parseInt(part[2].trim());

	        Calendar inputDate = new GregorianCalendar(year, month, day);

	        if (inputDate.get(Calendar.YEAR) != year || inputDate.get(Calendar.MONTH) != month
	                || inputDate.get(Calendar.DAY_OF_MONTH) != day) {
	            return false;
	        }

	        Calendar currentDate = Calendar.getInstance();

	        inputDate.set(Calendar.HOUR_OF_DAY, 0);
	        inputDate.set(Calendar.MINUTE, 0);
	        inputDate.set(Calendar.SECOND, 0);
	        inputDate.set(Calendar.MILLISECOND, 0);

	        currentDate.set(Calendar.HOUR_OF_DAY, 0);
	        currentDate.set(Calendar.MINUTE, 0);
	        currentDate.set(Calendar.SECOND, 0);
	        currentDate.set(Calendar.MILLISECOND, 0);

	        return inputDate.after(currentDate);

	    } catch (NumberFormatException e) {
	        return false;
	    }
	}


}
