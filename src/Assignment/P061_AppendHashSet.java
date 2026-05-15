package Assignment;

import java.util.*;

public class P061_AppendHashSet {
	public static void main(String[] args) {
		System.out.println("--- HashSet Demonstration ---");
		
		HashSet<String> fruitSet = new HashSet<>();
		
		fruitSet.add("Apple");
		fruitSet.add("Banana");
		fruitSet.add("Cherry");
		
		System.out.println("Original Set "+fruitSet);
		String newElement = "Mango";
		fruitSet.add(newElement);
		
		System.out.println("\n--- After Adding '" + newElement + "' ---");
        System.out.println("Updated HashSet: " + fruitSet);
	}
}
