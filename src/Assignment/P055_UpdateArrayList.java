package Assignment;

import java.util.*;

public class P055_UpdateArrayList {
	
	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<>();
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Cherry");
		fruits.add("Date");
		
		System.out.println("--- Original List ---");
		System.out.println(fruits);
		
		String oldFruit = fruits.set(1, "Mango");
		System.out.println("Replaced '" + oldFruit + "' with 'Mango' at index 1.");
		
		System.out.println("--- Updated List");
		System.out.println(fruits);
	}

}
