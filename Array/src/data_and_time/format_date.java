package data_and_time;
import java.time.*;
import java.time.format.*;

import java.time.LocalDate;

public class format_date {

	public static void main(String[] args) {
		LocalDate date= LocalDate.now();// date is variable localdate.now its take the date in system at now
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");	
		System.out.println(date.format(f));
	}

}
