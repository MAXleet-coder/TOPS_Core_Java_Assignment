package Assignment;

import java.util.*;
class InsufficientBalanceException extends Exception{
	public InsufficientBalanceException(String message) {
		super(message);
	}
}

public class P042_CustomBankException {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int accountBalance = 2000;
		System.out.println("Account balance is: "+accountBalance);
		System.out.print("Enter withdraw amount: ");
		
		if(sc.hasNextInt()) {
			int withdrawAmount = sc.nextInt();
			
			try {
				accountBalance = performWithdrawal(accountBalance, withdrawAmount);
			}
			
			catch(InsufficientBalanceException e) {
				System.out.println(e.getMessage());
			}
		}
		else {
			System.out.println("Error: Please enter a valid number.");
		}
		sc.close();
	}
	
	public static int performWithdrawal(int balance, int amount) throws InsufficientBalanceException {
		if(amount > balance) {
			int deficit = amount - balance;
			throw new InsufficientBalanceException("Sorry, insufficient balance you need more " + deficit + " Rs. To perform this transaction.");
		}
		else {
			balance -= amount;
			System.out.println("Transaction successful! Please collect your cash.");
			System.out.println("Remaining balance is: " + balance);
			return balance;
		}
	}
}
