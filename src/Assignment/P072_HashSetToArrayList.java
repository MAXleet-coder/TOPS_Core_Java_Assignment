package Assignment;

import java.util.*;
public class P072_HashSetToArrayList{
	public static void main(String[] args) {
		HashSet<String> progLangs = new HashSet<>();
		progLangs.add("Java");
		progLangs.add("Python");
		progLangs.add("C++");
		progLangs.add("JavaScript");
		
		System.out.println(" Original HashSet : " + progLangs);
		
		List<String> langsList = new ArrayList<>(progLangs);
		System.out.println("\n Converted ArrayList");
		System.out.println(langsList);
	}

}
