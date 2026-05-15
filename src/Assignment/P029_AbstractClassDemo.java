package Assignment;

abstract class Parent{
	public abstract void message();
}

class FirstSubclass extends Parent{

	@Override
	public void message() {
		// TODO Auto-generated method stub
		System.out.println("This is first subclass");
	}
	
}

class SecondSubclass extends Parent{

	@Override
	public void message() {
		// TODO Auto-generated method stub
		System.out.println("This is second subclass");
		
	}
	
}

public class P029_AbstractClassDemo {
	public static void main(String[] args) {
		FirstSubclass obj1 = new FirstSubclass();
		SecondSubclass obj2 = new SecondSubclass();
		
		obj1.message();
		obj2.message();
	}
}
