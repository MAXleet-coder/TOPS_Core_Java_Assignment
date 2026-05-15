package Assignment;

class PrintNumber{
	public void printn(int num) {
		System.out.println("Printing Integer value: "+num);
	}
	public void printn(double num) {
		System.out.println("Printing Double value: "+num);
		
	}
	
	public void printn(float num) {
		System.out.println("Printing float value: "+num);
	}
	
	public void printn(long num) {
		System.out.println("Printing long value: "+num);
	}
}

public class P021_Print_Number {
	public static void main(String[] args) {
		PrintNumber printer = new PrintNumber();
		printer.printn(42);  
	    printer.printn(3.14159);           
	    printer.printn(9.81f);             
	    printer.printn(987654321012345L);
	}

}
