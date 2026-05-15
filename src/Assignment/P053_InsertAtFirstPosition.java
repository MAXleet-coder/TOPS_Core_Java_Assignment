package Assignment;

import java.util.*;
public class P053_InsertAtFirstPosition {
	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<>();
		cities.add("New York");
		cities.add("London");
		cities.add("Tokyo");
		
		System.out.println("--- Original List ---");
		System.out.println(cities);
		
		cities.add(0,"Paris");
		
		System.out.println("\n--- Updates List ---");
		System.out.println(cities);
	}

}
