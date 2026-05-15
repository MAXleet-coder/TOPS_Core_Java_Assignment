package Assignment;

public class P038_NestedTryCatch {
	public static void main(String[] args) {
		try {
			try {
				System.out.println("-> Executing inner try block...");
				int div = 30/0;
				System.out.println("Division Result: "+div);
			}
			
			catch(ArithmeticException e) {
				System.out.println("   [Inner Catch]: Caught ArithmeticException - Cannot divide by zero.");
			}
			
			System.out.println("\n-> Back to outer try block...");
			int a[] = new int[5];
			a[5] = 100;
		}
		
		catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   [Outer Catch]: Caught ArrayIndexOutOfBoundsException - Index out of bounds.");
        }
		
		catch (Exception e) {
            System.out.println("   [Outer Catch]: Caught a generic Exception.");
        }
	}

}
