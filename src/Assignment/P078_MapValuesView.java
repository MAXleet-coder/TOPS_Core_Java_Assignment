package Assignment;

import java.util.*;

public class P078_MapValuesView {
	public static void main(String[] args) {
		System.out.println("--- Map Values View Demonstration ---");
		
		HashMap<Integer, String> employeeRoles = new HashMap<>();
		employeeRoles.put(101,"Manager");
		employeeRoles.put(102,"Developer");
		employeeRoles.put(103,"Designer");
		
		employeeRoles.put(104, "Developer");
		System.out.println("Original Map : " + employeeRoles);
		
		Collection<String> rolesView = employeeRoles.values();
		
		System.out.println("\n--- Extracted Values ---");
		System.out.println("Values Collection: " + rolesView);
		
		System.out.println("\n--- The 'View' Effect ---");
		employeeRoles.put(105, "Data Scientist");
		
		System.out.println("Updated Values Collection: " + rolesView);
		
		
	}
}
