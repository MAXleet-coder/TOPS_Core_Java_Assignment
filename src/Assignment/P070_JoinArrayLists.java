package Assignment;

import java.util.*;

public class P070_JoinArrayLists {
	public static void main(String[] args) {
		ArrayList<String> list1 = new ArrayList<>();
		list1.add("Alvin");
		list1.add("Brian");
		list1.add("Chadwick");
		
		ArrayList<String> list2 = new ArrayList<>();
		list2.add("Dean");
		list2.add("Eve");
		list2.add("Fredrick");
		
		System.out.println("--- The Lists ---");
		System.out.println("List 1 : "+ list1);
		System.out.println("List 2 : "+ list2);
		
		ArrayList<String> allLists = new ArrayList<>();
		allLists.addAll(list1);
		allLists.addAll(list1);
		
		System.out.println("Combined Lists : "+ allLists);
	}
}
