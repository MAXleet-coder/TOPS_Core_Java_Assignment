package Assignment;

class SleepyThread extends Thread{
	private String threadName;

	public SleepyThread(String threadName) {
		this.threadName = threadName;
	}
	
	@Override
	public void run() {
		System.out.println(threadName + " has started");
		try {
			for(int i = 1; i<=3; i++) {
				System.out.println(threadName + " is executing step " + i);
				Thread.sleep(2000);
			}
			
		} catch (InterruptedException e) {
			// TODO: handle exception
			System.out.println(threadName + " was interrupted");
		}
		System.out.println(threadName + " has finished");
	}	
}

public class P046_ThreadSleepDemo {
	public static void main(String[] args) {
		System.out.println("--- Starting Main Execution ---");
		
		SleepyThread t1 = new SleepyThread("Thread-A");
		SleepyThread t2 = new SleepyThread("Thread-B");
		
		t1.start();
		t2.start();
		
		System.out.println("--- Main method has dispatched the threads ---");
	}

}
