package Assignment;

import java.util.*;

public class P009_Count_char_digit_space_in_string {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string: ");
		String str = sc.nextLine();
		
		int chars = 0;
		int spaces = 0;
		int nums = 0;
		int others = 0;
		
		for(int i = 0; i<str.length(); i++) {
			char ch = str.charAt(i);
			
			if (Character.isLetter(ch)) {
				chars++;
			}
			
			else if (Character.isDigit(ch)) {
				nums++;
			}
			
			else if (Character.isWhitespace(ch)) {
				spaces++;
			}
			else {
				others++;
			}
			
					
		}
		System.out.println("\nAnalysis Results:");
        System.out.println("Letters: " + chars);
        System.out.println("Numbers: " + nums);
        System.out.println("Spaces:  " + spaces);
        System.out.println("Others:  " + others);
        
        sc.close();
	}

}
