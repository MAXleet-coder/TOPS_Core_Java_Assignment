package Assignment;

import java.util.*;

public class P005_Sum_and_avg_of_5_nums {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		int avg;
		int arr[] = new int[5];
		System.out.print(" Enter the 5 numbers: ");
		for(int i = 0; i<5; i++) {
			arr[i] = sc.nextInt();
			sum += arr[i];
		}
		avg = sum/5;
		
		System.out.println(" The sum is "+sum);
		System.out.println(" The average is "+avg);
		sc.close();
	}

}
