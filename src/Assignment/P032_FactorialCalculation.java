package Assignment;

import java.util.*;

class Factorial{
	public static long Factorial(long n) {
		if(n< 0) {
			System.out.println("Error: Factorial is not defined for negative numbers.");
            return -1;
		}
		
		else if(n == 0) {
			return 1;
		}
		else {
			return n * Factorial(n-1);
		}
	}
}

public class P032_FactorialCalculation {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		
		System.out.print("Enter the number: ");
		if(sc.hasNextInt()) {
			int num  = sc.nextInt();
			
			long result = Factorial.Factorial(num);
			
			if(result != -1) {
				System.out.println("Factorial: "+result);
			}
		}
		else {
			System.out.println("Error: Please enter a valid integer.");
		}
		sc.close();
	}

}
