package Assignment;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class P012_Display_time {
	public static void main(String[] args) {
		LocalTime currentTime = LocalTime.now();
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
		System.out.println("Current System Time: "+currentTime.format(formatter));
	}

}
