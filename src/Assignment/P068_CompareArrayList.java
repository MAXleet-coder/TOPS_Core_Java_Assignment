package Assignment;

import java.util.*;

public class P068_CompareArrayList {
	public static void main(String[] args) {
		ArrayList<String> list1 = new ArrayList<>();
		list1.add("Red");
		list1.add("White");
		list1.add("Blue");
		list1.add("Orange");
		list1.add("Pink");
		
		ArrayList<String> list2 = new ArrayList<>();
		list2.add("Red");
		list2.add("White");
		list2.add("Blue");
		list2.add("Pink");
		
		System.out.println("--- The Lists ---");
		System.out.println("List 1 : "+list1);
		System.out.println("List 2 : "+list2);
		
		System.out.println("Are List1 and List2 exactly the same? : "+ list1.equals(list2));
	}

}
