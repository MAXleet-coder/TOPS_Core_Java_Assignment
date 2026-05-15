package Assignment;

import java.util.*;

public class P054_RetrieveElement {
	public static void main(String[] args) {
		ArrayList<String> programmingLanguages = new ArrayList<>();
		programmingLanguages.add("Java");
		programmingLanguages.add("Python");
		programmingLanguages.add("C++");
		programmingLanguages.add("JavaScript");
		
		System.out.println("--- Full List ---");
		System.out.println(programmingLanguages);
		
		String firstElement = programmingLanguages.get(0);
        System.out.println("Element at index 0: " + firstElement);
        
        String thirdElement = programmingLanguages.get(2);
        System.out.println("Element at index 2: " + thirdElement);
        
        int lastIndex = programmingLanguages.size() - 1;
        String lastElement = programmingLanguages.get(lastIndex);
        System.out.println("The last element is "+lastIndex);
        
		
	}
}
