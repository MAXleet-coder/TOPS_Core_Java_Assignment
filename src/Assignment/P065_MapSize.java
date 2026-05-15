package Assignment;

import java.util.HashMap;

public class P065_MapSize {
	public static void main(String[] args) {
		System.out.println(" --- HashMap Size Demonstration ---");
		HashMap<Integer, String>studentMap = new HashMap<>();
		System.out.println(" Initial size of the map: " + studentMap.size());
		
		studentMap.put(101, "Alexander");
		studentMap.put(102, "Benjamin");
		studentMap.put(103, "Charles");
		studentMap.put(104, "Donald");
		studentMap.put(105, "Evan");
		
		System.out.println("\n Current Map : " + studentMap);
		int totalMappings = studentMap.size();
		
		System.out.println("\n Total number of key-value mappings are : "+ totalMappings);
	}

}
