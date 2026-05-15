package Assignment;

import java.util.*;

public class P066_ReverseArrayList {
	public static void main(String[] args) {
		ArrayList<String> countDown = new ArrayList<>();
		countDown.add("One");
		countDown.add("Two");
		countDown.add("Three");
		countDown.add("Four");
		countDown.add("Five");
		System.out.println("--- Original List ---");
        System.out.println(countDown);
        
        Collections.reverse(countDown);
        
        System.out.println("\n--- Reversed List ---");
        System.out.println(countDown);
	}
}
