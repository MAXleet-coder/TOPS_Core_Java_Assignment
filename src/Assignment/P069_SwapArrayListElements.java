package Assignment;

import java.util.*;
public class P069_SwapArrayListElements {
	public static void main(String[] args) {
		ArrayList<String> color = new ArrayList<>();
		color.add("Red");
		color.add("Green");
		color.add("Blue");
		color.add("Yellow");
		color.add("Purple");
		
		System.out.println("--- Original List ---");
		System.out.println(color);
		
		System.out.println("\n Swapping Process");
		Collections.swap(color, 0, 2);
		
		System.out.println("\n --- Updated List ---");
		System.out.println(color);
	}

}
