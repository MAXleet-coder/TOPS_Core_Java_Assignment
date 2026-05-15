package Assignment;

public class P048_TestMultiPriority1 extends Thread{
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Running Thread Name: " + this.getName() + " | Priority: " + this.getPriority());
	}
	
	public static void main(String[] args) {
		System.out.println("--- Starting Thread Priority Demo ---");
		P048_TestMultiPriority1 m1 = new P048_TestMultiPriority1();
		P048_TestMultiPriority1 m2 = new P048_TestMultiPriority1();
		
		m1.setName("mythread-1");
		m2.setName("mythread-2");
		
		m1.setPriority(MIN_PRIORITY);
		m2.setPriority(MAX_PRIORITY);
		
		m1.start();
		m2.start();
	}

}
