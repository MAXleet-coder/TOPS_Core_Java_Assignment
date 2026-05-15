package Assignment;

import java.util.*;

public class P057_SearchArrayList {
	public static void main(String[] args) {
		ArrayList<String> animals = new ArrayList<>();
		animals.add("Lion");
		animals.add("Tiger");
		animals.add("Elephant");
		animals.add("Panther");
		animals.add("Bear");
		
		System.out.println("--- Animal List ---");
		System.out.println(animals);
		System.out.println("------------------\n");
		
		String searchTarget1 = "Elephant";
		String searchTarget2 = "Wolf";
		
		System.out.println("--- Method 1: Using .contains() ---");
		if(animals.contains(searchTarget1)) {
			System.out.println("Success: "+ searchTarget1 + " is in the list");
		}
		else {
			System.out.println("Success: "+ searchTarget1 + " is not in the list");
		}
		
		if(animals.contains(searchTarget2)) {
			System.out.println("Success: "+ searchTarget2 + " is in the list");
		}
		else {
			System.out.println("Success: "+ searchTarget2 + " is not in the list");
		}
		
		System.out.println("--- Method 2: Using .indexOf() ---");
		
		int position = animals.indexOf(searchTarget1);
		
		if(position == -1) {
			System.out.println(" "+ searchTarget1 + " was found at index "+ position);
		}
		else {
			System.out.println(" "+ searchTarget1 + " was not found");
		}
		
		
				
	}
}
