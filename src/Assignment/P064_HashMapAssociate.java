package Assignment;

import java.util.*;

public class P064_HashMapAssociate {
	public static void main(String[] args) {
		System.out.println("--- HashMap Demonstration ---");
		
		HashMap<Integer, String>employeeMap = new HashMap<>();
		employeeMap.put(101, "Alice");
		employeeMap.put(102, "Bob");
		employeeMap.put(103, "Chandler");
		employeeMap.put(104, "Daniel");
		employeeMap.put(105, "Ethan");
		
		System.out.println("Original HashMap : "+ employeeMap);
		
		System.out.println("\n--- Updating an existing key ---");
        System.out.println("Associating key '102' with a new value ('Bruce')...");
        
        employeeMap.put(102,"Bruce");
        System.out.println("Updated HashMap : "+ employeeMap);
        
	}
}
