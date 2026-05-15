package Assignment;

class MyRunnable implements Runnable{
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Thread started: "+Thread.currentThread().getName());
		for(int i = 1; i<=5; i++) {
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				System.out.println("Thread was interrupted.");
			}
			System.out.println("Thread finished: " + Thread.currentThread().getName());
		}
	}
}

public class P044_RunnableExample {
	public static void main(String[] args) {
		MyRunnable task = new MyRunnable();
		Thread thread = new Thread(task);
		thread.start();
		System.out.println("Main thread logic is running independently...");
	}
	 
}
