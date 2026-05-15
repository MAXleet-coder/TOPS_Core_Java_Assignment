package Assignment;

import java.util.Scanner;

class Validate{
	public static void validate(int age) {
		if(age < 18) {
			throw new ArithmeticException("not valid");
		}
		
		else {
			System.out.println("Welcome to vote");
		}
	}
}
public class P041_ValidateAge {
	public static void main(String[] args) {
		Validate v = new Validate();
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your age: ");
		
		if(sc.hasNextInt()) {
			int age = sc.nextInt();
			try {
				v.validate(age);
			}
			catch(ArithmeticException e) {
				System.out.println("Voting Error: " + e.getMessage());
			}
		}
		else {
			System.out.println("Invalid input. Please enter a number");
		}
		
		sc.close();
	}
	

}
