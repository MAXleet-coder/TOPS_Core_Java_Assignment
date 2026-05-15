package Assignment;

// 1. The Base Parent Class
class Shape1 {
    public void printShape() {
        System.out.println("This is shape");
    }
}

// 2. Child Class inheriting from Shape
class Rectangle1 extends Shape1 {
    public void printRectangle() {
        System.out.println("This is rectangular shape");
    }
}

// 3. Another Child Class inheriting from Shape
class Circle1 extends Shape1 {
    public void printCircle() {
        System.out.println("This is circular shape");
    }
}

// 4. Subclass inheriting from Rectangle (Multi-level inheritance)
class Square1 extends Rectangle1 {
    // Explicit default constructor to ensure proper initialization
    public Square1() { 
        super(); 
    }

    public void printSquare() {
        System.out.println("Square is a rectangle");
    }
}

// 5. The Main Class to execute the logic
public class P035_ShapeInheritance {
    public static void main(String[] args) {
        
        System.out.println("--- Executing from Square Object ---");
        
        // Creating an object of the Square class
        Square1 sq = new Square1();
        
        // Calling the method of the 'Shape' class using the Square object
        sq.printShape();
        
        // Calling the method of the 'Rectangle' class using the Square object
        sq.printRectangle();
        
        // Calling its own method 
        sq.printSquare();
    }
}