package Assignment;

class DaemonThreadDemo extends Thread{
	public DaemonThreadDemo(String name) {
		// TODO Auto-generated constructor stub
		super(name);
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		if (this.isDaemon()) {
            System.out.println(this.getName() + " is running as a Daemon (Background) Thread.");
        } else {
            System.out.println(this.getName() + " is running as a User (Normal) Thread.");
        }
	}
}

public class P049_DaemonDemoMain {
	public static void main(String[] args) {
		System.out.println("--- Starting Daemon Thread Demo ---");
		
		DaemonThreadDemo t1 = new DaemonThreadDemo("Thread-1");
		DaemonThreadDemo t2 = new DaemonThreadDemo("Thread-2");
		
		t1.setDaemon(true);
		
		System.out.println("Check: Is " + t1.getName() + " a daemon? " + t1.isDaemon());
        System.out.println("Check: Is " + t2.getName() + " a daemon? " + t2.isDaemon());
        
        System.out.println("--- Starting the threads ---");
        
        t1.start();
        t2.start();
		
		
	}
}
