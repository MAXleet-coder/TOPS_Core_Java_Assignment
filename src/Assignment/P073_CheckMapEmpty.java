package Assignment;

import java.util.*;

public class P073_CheckMapEmpty {
	public static void main(String[] args) {
		System.out.println("--- Map Empty Check Demonstration ---");
		HashMap<String, Integer> cityPop = new HashMap<>();
		cityPop.put("Tokyo", 340000);
		cityPop.put("San Francisco", 430000);
		
		System.out.println("Is the map empty? " + cityPop.isEmpty());
		
		cityPop.clear();
		
		System.out.println("Is the map empty? " + cityPop.isEmpty());
	}

}
