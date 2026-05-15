package Assignment;

import java.util.*;
public class P067_ExtractArrayList {
	public static void main(String[] args) {
		ArrayList<String> alphabet = new ArrayList<>();
		alphabet.add("A");
		alphabet.add("B");
		alphabet.add("C");
		alphabet.add("D");
		alphabet.add("E");
		alphabet.add("F");
		
		System.out.println("--- Original List ---");
		System.out.println(alphabet);
		
		List<String> extractedView = alphabet.subList(2, 5);
		
		System.out.println("\n--- Extracted Portion (View) ---");
		System.out.println(extractedView);
		
		ArrayList<String> independentSlicing = new ArrayList<>(alphabet.subList(2, 5));
		System.out.println("\n--- Extracted Portion (Independent Copy) ---");
		System.out.println(independentSlicing);
	}

}
