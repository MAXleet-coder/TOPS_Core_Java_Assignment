package Assignment;

import java.util.*;

public class P051_ColorArrayList {
	public static void main(String[] args) {
		System.out.println("--- ArrayList Demonstration ---");
		
		ArrayList<String> colorList = new ArrayList<>();
		
		colorList.add("Red");
		colorList.add("Blue");
		colorList.add("Green");
		colorList.add("Yellow");
		colorList.add("Purple");
		
		System.out.println("List of Color "+ colorList);
		for(String color: colorList) {
			System.out.println("-" + color);
		}
		
		
	}
}
