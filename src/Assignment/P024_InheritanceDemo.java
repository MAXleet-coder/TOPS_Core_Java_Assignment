package Assignment;

class ParentClass{
	public void printParent() {
		System.out.println("This is parent class");
	}
}

class ChildClass extends ParentClass{
	public void printChild() {
		System.out.println("This is child class");
	}
}

public class P024_InheritanceDemo {
	public static void main(String[] args) {
		ParentClass parentObj = new ParentClass();
		ChildClass childObj = new ChildClass();
		
		parentObj.printParent();
		childObj.printChild();
		childObj.printParent();
	}
}
