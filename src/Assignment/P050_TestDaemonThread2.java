package Assignment;

public class P050_TestDaemonThread2 extends Thread {
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName() + " is running.");
	}
	
	public static void main(String[] args) {
		System.out.println("--- Testing Late Daemon Setting ---");
		P050_TestDaemonThread2 t1 = new P050_TestDaemonThread2();
		t1.setName("Thread-1");
		
		P050_TestDaemonThread2 t2 = new P050_TestDaemonThread2();
		t2.setName("Thread-2");
		
		t1.start();
		
		try {
			System.out.println("Attempting to set t1 as a Daemon...");
            t1.setDaemon(true);
		} catch (IllegalThreadStateException e) {
			// TODO: handle exception
			System.out.println("Exception caught: " + e.toString());
            System.out.println("Fatal Error: You cannot change a thread to a daemon after it has started!");
		}
		
		t2.start();
	}
}
