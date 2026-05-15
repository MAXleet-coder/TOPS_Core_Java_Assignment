package Assignment;

public class P039_CommandLineDivision {
	public static void main(String[] args) {
		try {
			int num1 = Integer.parseInt(args[0]);
			int num2 = Integer.parseInt(args[1]);
			
			int result = num1/num2;
			
			System.out.println("Result: "+result);
		}
		
		catch(ArithmeticException e) {
			System.out.println("Exception in thread main " + e);
		}
		
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Error: Please provide exactly two numbers as arguments.");
		}
		
		catch(NumberFormatException e) {
			System.out.println("Error: Please provide valid integers, not text.");
		}
	}

}
