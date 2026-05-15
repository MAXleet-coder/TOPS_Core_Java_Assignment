package Assignment;

import java.util.*;

public class P058_SortArrayList {
	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<>();
		fruits.add("Mango");
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Orange");
		fruits.add("Grapes");
		
		System.out.println("--- Original List ---");
		System.out.println(fruits);
		
		Collections.sort(fruits);
		System.out.println("\n--- Sorted List (Ascending)---");
		System.out.println(fruits);
		
		Collections.sort(fruits, Collections.reverseOrder());
		System.out.println("\n--- Sorted List (Descending)---");
		System.out.println(fruits);
	}
}
