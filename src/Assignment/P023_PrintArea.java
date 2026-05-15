package Assignment;

class AreaCalculator{
	public void printArea(int l, int b) {
		int area = l*b;
		System.out.println("Area of rectange: "+area);
	}
	
	public void printArea(int s) {
		int area = s*s;
		System.out.println("Area of square: "+area);
	}
}

public class P023_PrintArea {
	public static void main(String[] args) {
		AreaCalculator calc = new AreaCalculator();
		calc.printArea(5, 10);
		calc.printArea(6);
	}
}
