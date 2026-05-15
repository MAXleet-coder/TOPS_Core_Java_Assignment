package Assignment;

import java.util.*;

public class P063_HashSetSize {
	public static void main(String[] args) {
		HashSet<String> carBrand = new HashSet<>();
		carBrand.add("Chevrolet");
		carBrand.add("Toyota");
		carBrand.add("BMW");
		carBrand.add("Nissan");
		carBrand.add("Telsa");
		
		System.out.println("--- Original Set ---");
		System.out.println("Current set "+ carBrand);
		
		int totalElements = carBrand.size();
		System.out.println("Total number of elements in the hashset "+totalElements);
	}
}
