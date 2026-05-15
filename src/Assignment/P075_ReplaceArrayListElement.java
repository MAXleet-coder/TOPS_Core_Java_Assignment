package Assignment;

import java.util.*;

public class P075_ReplaceArrayListElement {
	public static void main(String[] args) {
		System.out.println("--- ArrayList Element Replacement ---");
		
		ArrayList<String> devices = new ArrayList<>();
		devices.add("Laptop");
		devices.add("Tablet");
		devices.add("Smartphone");
		devices.add("Smart Fridge");
		
		System.out.println("Original List");
		System.out.println(devices);
		
		String newDevice = "Desktop";
		
		String oldDevice = devices.set(1, newDevice);
		
		System.out.println("\n Replaced " + oldDevice + " with "  + newDevice);
		
		System.out.println("\n Updated List");
		System.out.println(devices);
		
		
	}
}
