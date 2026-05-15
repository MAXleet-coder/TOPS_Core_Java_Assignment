package Assignment;

import java.util.*;

public class P076_PrintArrayListByPosition {
	public static void main(String[] args) {
		ArrayList<String> daysOfWeeks = new ArrayList<>();
		daysOfWeeks.add("Monday");
		daysOfWeeks.add("Tuesday");
		daysOfWeeks.add("Wednesday");
		daysOfWeeks.add("Thrusday");
		daysOfWeeks.add("Friday");
		
		for(int i = 0; i < daysOfWeeks.size(); i++) {
			String currentDay = daysOfWeeks.get(i);
			System.out.println("Position " + i + ": " + currentDay);
		}
		
		
	}
}
