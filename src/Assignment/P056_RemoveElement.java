package Assignment;

import java.util.*;

public class P056_RemoveElement {
	public static void main(String[] args) {
		ArrayList<String> colors = new ArrayList<>();
		colors.add("Red");
		colors.add("Blue");
		colors.add("Green");
		colors.add("Purple");
		colors.add("Yellow");
		
		System.out.println("--- Original List ---");
		System.out.println(colors);
		
		String removedColor = colors.remove(2);
		System.out.println("\n--- Removal Process ---");
		System.out.println("Succcessfully removed " + removedColor);
		
		System.out.println("\n--- Updated List ---");
		System.out.println(colors);
	}
}
