package Assignment;

abstract class Shape{
	public abstract void RectangleArea(double length, double breadth);
	public abstract void SquareArea(double side);
	public abstract void CircleArea(double radius);
}

class Area extends Shape{

	@Override
	public void RectangleArea(double length, double breadth) {
		// TODO Auto-generated method stub
		double area = length * breadth;
		System.out.println("Area of Rectangle: "+ area);
		
	}

	@Override
	public void SquareArea(double side) {
		// TODO Auto-generated method stub
		double area = side*side;
		System.out.println("Area of Square: "+ area);
	}

	@Override
	public void CircleArea(double radius) {
		// TODO Auto-generated method stub
		double area = (22/7) * radius * radius;
		System.out.println("Area of Circle: "+ area);
		
	}
	
	
}
public class P033_ShapeArea {
	public static void main(String[] args) {
		Area calc = new Area();
		calc.RectangleArea(5.0, 10.0);
		calc.SquareArea(4.0);
		calc.CircleArea(3.5);
	}

}
