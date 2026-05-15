package Assignment;

import java.util.*;

public class P071_HashSetToArray {
	public static void main(String[] args) {
		HashSet<String> fruitsSet = new HashSet<>();
		fruitsSet.add("Apple");
		fruitsSet.add("Banana");
		fruitsSet.add("Mango");
		fruitsSet.add("Orange");
		
		System.out.println("Original HashSet : " + fruitsSet);
		
		String[] fruitsArray = fruitsSet.toArray(new String[0]);
		
		System.out.println("\n--- Converted Array ---");
		System.out.println("Standard Array : " + Arrays.toString(fruitsArray));
		
	}
}
