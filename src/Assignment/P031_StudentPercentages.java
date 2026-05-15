package Assignment;

abstract class Marks {
    public abstract double getPercentage();
}

class A extends Marks {
    double mark1, mark2, mark3;
    
    public A(double m1, double m2, double m3) {
        this.mark1 = m1;
        this.mark2 = m2;
        this.mark3 = m3;
    }

    @Override
    public double getPercentage() {
        return (mark1 + mark2 + mark3) / 3.0;
    }
}

class B extends Marks {
    double mark1, mark2, mark3, mark4; // Fixed missing comma
    
    public B(double m1, double m2, double m3, double m4) { // Changed constructor to B
        this.mark1 = m1;
        this.mark2 = m2;
        this.mark3 = m3;
        this.mark4 = m4;
    }

    @Override
    public double getPercentage() {
        return (mark1 + mark2 + mark3 + mark4) / 4.0;
    }
}

public class P031_StudentPercentages {
    public static void main(String[] args) {
        A studA = new A(85, 90, 80);
        B studB = new B(75, 88, 92, 80);
        
        System.out.println("Student A Percentage: " + String.format("%.2f", studA.getPercentage()) + "%");
        System.out.println("Student B Percentage: " + String.format("%.2f", studB.getPercentage()) + "%");
    }
}