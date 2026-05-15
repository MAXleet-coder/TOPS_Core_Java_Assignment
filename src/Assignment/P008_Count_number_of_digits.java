package Assignment;

import java.util.*;

public class P008_Count_number_of_digits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.print(" Enter the number: ");
			int num = sc.nextInt();
			int temp = num;
			int count = 0;
			int rem;
			
			if(num < 0) {
				System.out.println("Enter a positive number");
				continue;
			}
			
			else {
				while(temp != 0) {
					rem = temp%10;
					count++;
					temp /= 10;
					
				}
			}
			System.out.println("The number of digits are "+count);
			break;
		}
		
	}

}
