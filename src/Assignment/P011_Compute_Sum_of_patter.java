package Assignment;

import java.util.*;

public class P011_Compute_Sum_of_patter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		if(sc.hasNextInt()) {
		int n = sc.nextInt();
		
		int nn = n*10 + n;
		int nnn = n*100 + nn;
		
		int sum = n + nn + nnn;
		System.out.printf("%d + %d + %d = %d\n", n, nn, nnn, sum);
		sc.close();
	    }
		else {
            System.out.println("Error: Please enter a valid integer.");
		}

}
}