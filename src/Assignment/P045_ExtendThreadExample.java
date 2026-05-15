package Assignment;

class MyCustomThread extends Thread{
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Thread started: " +Thread.currentThread().getName());
		
		for(int i = 1; i<=5l; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				System.out.println("Thread was interrupted");
			}
		}
		System.out.println("Thread finished "+ Thread.currentThread().getName());
	}
}

public class P045_ExtendThreadExample {
	public static void main(String[] args) {
		MyCustomThread thread1 = new MyCustomThread();
		thread1.setName("Worker-Thread-1");
		thread1.start();
		System.out.println("Main thread logic is running independently...");
	}
	
}
