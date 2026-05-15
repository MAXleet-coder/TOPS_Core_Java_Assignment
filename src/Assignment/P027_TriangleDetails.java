package Assignment;

class Triangle{
	double s1;
	double s2;
	double s3;
	
	public Triangle() {
		s1 = 3.0;
		s2 = 4.0;
		s3 = 5.0;
	}
	
	public void Peri() {
		double peri = s1+s2+s3;
		System.out.println("Perimeter: "+peri+" unit");
	}
	
	public void Area() {
		double s = (s1+s2+s3)/2;
		double area = Math.sqrt(s * (s - s1) * (s - s2) * (s - s3));
		System.out.println("Area :"+area);
	}
}

public class P027_TriangleDetails {
	public static void main(String[] args) {
		Triangle t = new Triangle();
		t.Peri();
		t.Area();
	}
}
