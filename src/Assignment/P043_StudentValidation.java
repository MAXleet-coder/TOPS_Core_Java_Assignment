package Assignment;

class AgeNotWithinRangeException extends Exception {
    public AgeNotWithinRangeException(String message) {
        super(message);
    }
}

class NameNotValidException extends Exception {
    public NameNotValidException(String message) {
        super(message);
    }
}

class Student {
    int rollNo;
    String name;
    int age;
    String course;
    
    // Fixed typo: AgeNotWithinRangeException
    public Student(int rollNo, String name, int age, String course) throws AgeNotWithinRangeException, NameNotValidException {
        if(age < 15 || age > 21) {
            // Fixed typo: AgeNotWithinRangeException
            throw new AgeNotWithinRangeException("AgeNotWithinRangeException: Age must be between 15 and 21. Provided: " + age);
        }
        
        if(!name.matches("^[a-zA-Z\\s]+$")) {
            throw new NameNotValidException("NameNotValidException: Name cannot contain numbers or special characters. Provided: '" + name + "'");
        }
        
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.course = course;
    }
    
    public void displayStudentInfo() {
        System.out.println("Student Registered Successfully -> Roll No: " + rollNo + 
                ", Name: " + name + ", Age: " + age + ", Course: " + course);
    }
}

public class P043_StudentValidation {
    public static void main(String[] args) {
        System.out.println("--- Test Case 1: Valid Student ---");
        try {
            Student s1 = new Student(101,"Rahul Sharma", 20, "Computer Science");
            s1.displayStudentInfo();
        }
        catch (AgeNotWithinRangeException | NameNotValidException e) {
            System.out.println(e.getMessage());
        }
        
        System.out.println("\n--- Test Case 2: Invalid Age ---");
        try {
            Student s2  = new Student(102,"Amit Patel", 23, "Mathematics");
            s2.displayStudentInfo();
        }
        catch(AgeNotWithinRangeException | NameNotValidException e) {
            System.out.println(e.getMessage());
        }
        
        System.out.println("\n--- Test Case 3: Invalid Name (Contains Numbers) ---");
        try {
            Student s3 = new Student(103, "John123", 19, "Physics");
            s3.displayStudentInfo();
        } catch (AgeNotWithinRangeException | NameNotValidException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- Test Case 4: Invalid Name (Contains Special Symbols) ---");
        try {
            Student s4 = new Student(104, "Priya_Singh!", 18, "Chemistry");
            s4.displayStudentInfo();
        } catch (AgeNotWithinRangeException | NameNotValidException e) {
            System.out.println(e.getMessage());
        }
    } 
} 