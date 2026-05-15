package Assignment;

public class P001_Greatest_of_3_nums {
	public static void main(String[] args) {
		int a = 5, b = 2, c=3;
		if(a > b && a > c) {
			System.out.println(a+" is the greatest of all three numbers");
		}
		else if (b > a && b > c) {
			System.out.println(b+" is the greatest of all three numbers");
		}
		else {
			System.out.println(c+" is the greatest of all three numbers");
		}
	}
}
