package Assignment;

class PrintSequence{
	public void print(int n, char c) {
		System.out.println("Method 1 called -> Integer: " + n + ", Character: " + c);
	}
	
	public void print(char c, int n) {
		System.out.println("Method 2 called -> Character: " + c + ", Integer: " + n);
	}
}

public class P022_PrintSequence {
	public static void main(String[] args) {
		PrintSequence obj = new PrintSequence();
		obj.print(10, 'A');
		
		obj.print('Z', 99);
	}
}
