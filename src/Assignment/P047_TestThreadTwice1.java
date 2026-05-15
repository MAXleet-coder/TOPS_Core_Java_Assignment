package Assignment;

public class P047_TestThreadTwice1 extends Thread{
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Thread is running");
	}
	public static void main(String[] args) {
		System.out.println("--- Testing Thread Double Start ---");
		P047_TestThreadTwice1 t1 = new P047_TestThreadTwice1();
		t1.start();
		try {
			t1.start();
		} catch (IllegalThreadStateException e) {
			// TODO: handle exception
			System.out.println("Exception caught: You cannot start a thread twice!");
            System.out.println("Error details: " + e);
		}
		
	}

}
