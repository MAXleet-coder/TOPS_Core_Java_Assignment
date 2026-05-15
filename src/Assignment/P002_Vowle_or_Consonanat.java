package Assignment;

import java.util.*;

public class P002_Vowle_or_Consonanat {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print(" Enter the character: ");
		String input = sc.next();
		if(input.length() > 1) {
			System.out.println("Error");
		}
		else {
			char c = input.charAt(0);
			if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
				c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U'){
			System.out.println(c+" is a vowel");
		}
		else {
			System.out.println(c+" is a consonant");
		}
		}
	}

}
