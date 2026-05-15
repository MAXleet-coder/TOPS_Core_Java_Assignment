package Assignment;

import java.util.*;

public class P052_IterateArrayList {
	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<>();
		
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Mango");
		fruits.add("Orange");
		
		System.out.println("--- Method 1: The standard for loop ---");
		
		for(int i = 0; i<fruits.size(); i++) {
			System.out.println("Index "+ i +": "+ fruits.get(i));
		}
		
		System.out.println("\n--- Method 2: The enhanced for-each loop ---");
		for(String fruit:fruits) {
			System.out.println(fruit);
		}
		
		System.out.println("\n--- Method 3: Using an Iterator ---");
		Iterator<String> iterator = fruits.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
		System.out.println("\n--- Method 4: The forEach() method with Lambda ---");
		fruits.forEach(fruit -> System.out.println(fruit));
	}

}
