package Assignment;

import java.util.Scanner;

public class P036_TryCatchDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print("Enter the num1: ");
			int num1 = sc.nextInt();
			System.out.print("Enter the num2: ");
			int num2 = sc.nextInt();
			
			int res = num1/num2;
			System.out.println("Result: "+res);
		}
		
		catch(ArithmeticException e) {
			System.out.println("Exception in thread main " + e);
		}
		
		finally {
			sc.close();
		}
		
		
	}
}
