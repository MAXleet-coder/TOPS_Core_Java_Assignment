package Assignment;

import java.util.*;

public class P077_RetainSameElements {
	public static void main(String[] args) {
		System.out.println("--- Set Intersection Demonstration ---");
		
		HashSet<String> set1 = new HashSet<>();
		set1.add("London");
		set1.add("Madrid");
		set1.add("Lisbon");
		set1.add("Rome");
		
		HashSet<String> set2 = new HashSet<>();
		set2.add("London");
		set2.add("Madrid");
		set2.add("Lisbon");
		set2.add("Paris");
		
		System.out.println(" Original Set1 : " + set1);
		System.out.println(" Original Set2 : " + set2);
		
		set1.retainAll(set2);
		System.out.println("\n Set1 and Set2 intersection " + set1);
		System.out.println(" Set2 unchanged " + set2);
	}
}
