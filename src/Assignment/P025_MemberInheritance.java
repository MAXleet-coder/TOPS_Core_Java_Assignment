package Assignment;

class Member{
	String name;
	int age;
	String phoneNumber;
	String address;
	double salary;
	
	public void printSalary() {
		System.out.println("Salary: $"+salary);
	}
}

class Employee extends Member{
	String specialization;
}

class Manager extends Member{
	String department;
}

public class P025_MemberInheritance {
	public static void main(String[] args) {
		Employee emp = new Employee();
		emp.name = "Alex Johnson";
		emp.age = 28;
		emp.phoneNumber = "555-0198";
		emp.address = "123 Tech Lane, Silicon Valley";
		emp.salary = 75000.00;
		emp.specialization = "Java Developer";
		
		Manager mgr = new Manager();
		mgr.name = "Sarah Conner";
		mgr.age = 42;
		mgr.phoneNumber = "555-8765";
		mgr.address = "456 Corporate Blvd, New York";
		mgr.salary = 120000.00;
		mgr.department = "IT Operations";
		
		// --- Printing Employee Details ---
	    System.out.println("--- Employee Details ---");
	    System.out.println("Name: " + emp.name);
	    System.out.println("Age: " + emp.age);
	    System.out.println("Phone: " + emp.phoneNumber);
	    System.out.println("Address: " + emp.address);
	    System.out.println("Specialization: " + emp.specialization);
	    emp.printSalary(); // Calling the inherited method

	    System.out.println(); // Blank line for readability

	    // --- Printing Manager Details ---
	    System.out.println("--- Manager Details ---");
	    System.out.println("Name: " + mgr.name);
	    System.out.println("Age: " + mgr.age);
	    System.out.println("Phone: " + mgr.phoneNumber);
	    System.out.println("Address: " + mgr.address);
	    System.out.println("Department: " + mgr.department);
	    mgr.printSalary(); // Calling the inherited method
	}
}
