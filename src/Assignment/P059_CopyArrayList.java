package Assignment;

import java.util.*;

public class P059_CopyArrayList {
	public static void main(String[] args) {
		ArrayList<String> originalList = new ArrayList<>();
		originalList.add("A");
		originalList.add("B");
		originalList.add("C");
		originalList.add("D");
		originalList.add("E");
		
		System.out.println("--- Original List ---");
        System.out.println("Original: " + originalList);
        
        // Method 1: Passing it into the Constructor
        ArrayList<String> copy1 = new ArrayList<>(originalList);
        
        System.out.println("\n--- Method 1: Constructor Copy ---");
        System.out.println("Copy 1: " + copy1);
        
        // Method 2: Using the .addAll() method
        ArrayList<String> copy2 = new ArrayList<>();
        copy2.addAll(originalList);
        
        System.out.println("\n--- Method 2: addAll() Copy ---");
        System.out.println("Copy 2: " + copy2);
        
        ArrayList<String> copy3 = new ArrayList<>(originalList.size());
        for(int i = 0; i<originalList.size(); i++) {
        	copy3.add("");
        }
        
        Collections.copy(copy3, originalList);
        System.out.println("\n--- Method 3: Collections.copy() ---");
        System.out.println("Copy 3: " + copy3);
        
        
        
        
        
	}
}
