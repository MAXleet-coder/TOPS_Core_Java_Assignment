package Assignment;

import java.util.*;

public class P074_IncreaseArrayListCapacity {
	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<>();
		cities.add("Seattle");
		cities.add("Portland");
		cities.add("Los Angeles");
		cities.add("Chicago");
		cities.add("Boston");
		
		System.out.println("Original List: " + cities);
		cities.ensureCapacity(100);
		
		cities.add("Houston");
		cities.add("Miami");
		
		System.out.println("\nUpdated List: " + cities);
        System.out.println("New Size (number of elements): " + cities.size());
	}

}
