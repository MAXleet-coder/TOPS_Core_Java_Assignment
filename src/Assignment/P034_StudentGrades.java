package Assignment;

import java.util.*;

class Grade{
	public static void displayGrade(int marks) {
		System.out.println("Grade: ");
		
		if(marks < 0 || marks >100) {
			System.out.println("Invalid Marks! Must be between 0 and 100.");
		}
		
		else if(marks >= 91) {
			System.out.println("AA");
		}
		
		else if(marks >=81) {
			System.out.println("AB");
		}

		else if(marks >=71) {
			System.out.println("BB");
		}

		else if(marks >=61) {
			System.out.println("BC");
		}

		else if(marks >=51) {
			System.out.println("CD");
		}

		else if(marks >=41) {
			System.out.println("DD");
		}
		else {
			System.out.println("Fail");
		}
	}
}

public class P034_StudentGrades {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your marks out of 100: ");
		
		if(sc.hasNextInt()) {
			int marks = sc.nextInt();
			Grade.displayGrade(marks);
		}
		else {
			System.out.println("Error: Please enter a valid number.");
		}
		sc.close();
	}
	
	
}
