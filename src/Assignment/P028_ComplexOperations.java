package Assignment;

import java.util.*;
class Complex{
	double real;
	double img;
	
	public Complex(double real, double img) {
		this.real = real;
		this.img = img;
	}
	
	public void print() {
		if(img >=0) {
			System.out.println(real + "+" +img+ "i");
		}
		else {
			System.out.println(real + "-" + Math.abs(img)+"i");
		}
	}
	
	public static void printSum(Complex c1, Complex c2) {
		double newReal = c1.real + c2.real;
		double newImg = c1.img + c2.img;
		Complex result = new Complex(newReal, newImg);
		System.out.print("Sum: ");
		result.print();
	}
	
	public static void printDiff(Complex c1, Complex c2) {
		double newReal = c1.real - c2.real;
		double newImg = c1.img - c2.img;
		Complex result = new Complex(newReal, newImg);
		System.out.print("Difference: ");
		result.print();
	}
	
	public static void printProduct(Complex c1, Complex c2) {
        double newReal = (c1.real * c2.real) - (c1.img * c2.img);
        double newImag = (c1.real * c2.img) + (c1.img * c2.real);
        Complex result = new Complex(newReal, newImag);
        
        System.out.print("Product:    ");
        result.print();
    }
}

public class P028_ComplexOperations {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter real part: ");
        double r1 = sc.nextDouble();
        System.out.print("Enter imaginary part: ");
        double i1 = sc.nextDouble();
        Complex c1 = new Complex(r1, i1);
        
        System.out.print("Enter real part: ");
        double r2 = sc.nextDouble();
        System.out.print("Enter imaginary part: ");
        double i2 = sc.nextDouble();
        Complex c2 = new Complex(r2, i2);
        
        Complex.printSum(c1, c2);
        Complex.printDiff(c1, c2);
        Complex.printProduct(c1, c2);
        
        sc.close();
	}

}
