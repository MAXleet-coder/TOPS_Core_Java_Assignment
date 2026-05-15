package Assignment;

import java.util.*;

public class P003_Leap_Year {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print(" Enter the year: ");
		
		int year = sc.nextInt();
		
		if(true) {
			boolean isLeap = false;
			
			if(year % 4 == 0) {
				
				if(year % 100 == 0) {
					
					if(year % 400 == 0) {
						isLeap = true;
					}
					else {
						isLeap = false;
					}
				}
				else {
					isLeap = true;
				}
			}
			else {
				isLeap = false;
			}
			
			if(isLeap) {
				System.out.println(year +" is a leap year");
			}
			
			else {
				System.out.println(year + " is not a leap year");
			}
			
		}
		else {
			System.out.println("Error: Please enter a valid numerical year.");
		}
		sc.close();
	}

}
