package day4;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Program_DateTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		LocalDateTime givenDay=LocalDateTime.parse("23/11/2026 16:30:00",formatter);
		System.out.println(givenDay);
		System.out.println(givenDay.getDayOfMonth());
		System.out.println(givenDay.getHour());
		
		LocalDateTime current=LocalDateTime.now();
		System.out.println(current);

	}

}
