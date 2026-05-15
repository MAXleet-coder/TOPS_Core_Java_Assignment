package Assignment;

public class P017_Check_if_String_Ends_With_or_Starts_With_another_String {
	public static void main(String[] args) {
		String str1 = "Java Exercises";
        String str2 = "Java Exercise";
        String suffix = "se";
        
        // Checking if the strings end with the specified suffix
        boolean check1 = str1.endsWith(suffix);
        boolean check2 = str2.endsWith(suffix);
        
        // Printing the results to match your exact requested output
        System.out.println("\"" + str1 + "\" ends with \"" + suffix + "\"? " + check1);
        System.out.println("\"" + str2 + "\" ends with \"" + suffix + "\"? " + check2);
	}
}
