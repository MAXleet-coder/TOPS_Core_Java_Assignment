package Assignment;

import java.util.*;

public class P062_IterateHashSet {
	public static void main(String[] args) {
		HashSet<String> cities = new HashSet<>();
		cities.add("New York");
		cities.add("London");
		cities.add("Rome");
		cities.add("Sydney");
		
		Iterator<String> itr = cities.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}
}
