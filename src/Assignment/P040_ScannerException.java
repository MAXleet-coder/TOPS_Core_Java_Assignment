package Assignment;

import java.util.*;

class ValueOutOfBoundException extends Exception{
	public ValueOutOfBoundException(String message) {
		super(message);
	}
}

public class P040_ScannerException {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] numbers = new int[10];
		
		try {
			for(int i = 0; i<10; i++) {
				System.out.print("Enter value "+(i+1)+":");
				int val = sc.nextInt();
				
				if(val < 10 || val >40) {
					throw new ValueOutOfBoundException("Value "+val+"is invalid. It must be between 10 and 40");
				}
				
				numbers[i] = val;
			}
			
			System.out.println("\nSuccess! All entered values are:");
			for(int num: numbers) {
				System.out.print(num+" ");
			}
			System.out.println();
		}
		
		catch(ValueOutOfBoundException e) {
			System.out.println("\n[Exception Caught] " + e.getMessage());
            System.out.println("Process terminated before all 10 values could be displayed.");
		}
		
		catch(Exception e) {
			System.out.println("\n[Error] Invalid input type. Please enter integers only.");
		}
		
		finally {
			sc.close();
		}
	}

}
