package Assignment;

abstract class Bank{
	public abstract int getBalance();
}

class BankA extends Bank{
	private int balance = 100;

	@Override
	public int getBalance() {
		// TODO Auto-generated method stub
		return balance;
	}
	
}

class BankB extends Bank{
	private int balance = 150;

	@Override
	public int getBalance() {
		// TODO Auto-generated method stub
		return balance;
	}
	
}

class BankC extends Bank{
	private int balance = 200;

	@Override
	public int getBalance() {
		// TODO Auto-generated method stub
		return balance;
	}
	
}

public class P030_BankAbstract {
	public static void main(String[] args) {
		BankA bA = new BankA();
		BankB bB = new BankB();
		BankC bC = new BankC();
		
		System.out.println("Balance in Bank A: $" + bA.getBalance());
        System.out.println("Balance in Bank B: $" + bB.getBalance());
        System.out.println("Balance in Bank C: $" + bC.getBalance());
		
	}
}
