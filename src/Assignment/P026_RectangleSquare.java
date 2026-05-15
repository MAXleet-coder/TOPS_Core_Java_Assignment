package Assignment;

class Rectangle{
	int l,b;
	
	public Rectangle(int l, int b) {
		this.l = l;
		this.b = b;
	}
	
	public void Area() {
		int area = l*b;
		System.out.println("Area: "+area);
	}
	
	public void Perimeter() {
		int peri = 2*(l+b);
		System.out.println("Perimeter: "+peri);
	}
}

class Square extends Rectangle{
	public Square(int s) {
		super(s,s);
	}
}

public class P026_RectangleSquare {
	public static void main(String[] args) {
		Rectangle rect = new Rectangle(4,5);
		rect.Area();
		rect.Perimeter();
		
		Square sq = new Square(4);
		sq.Area();
		sq.Perimeter();
	}
}
