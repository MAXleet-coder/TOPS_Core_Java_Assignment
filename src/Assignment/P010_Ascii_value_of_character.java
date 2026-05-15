package Assignment;

import java.util.*;

public class P010_Ascii_value_of_character {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the character: ");
		char ch = sc.next().charAt(0);
		int asciiValue = ch;
		
		System.out.println("The ASCII value of "+ch+" is "+asciiValue);
		sc.close();
	}
}
