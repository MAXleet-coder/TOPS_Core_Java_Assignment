package Assignment;

public class P018_String_Starts_With {
	public static void main(String[] args) {
		String str1 = "Red is favourite color";
		String str2 = "Orange is also my favourite color";
		String prefix = "Red";
		
		boolean check1 = str1.startsWith(prefix);
		boolean check2 = str2.startsWith(prefix);
		
		System.out.println(str1 + " Starts with " + prefix + "? " + check1);
        System.out.println(str2 + " Starts with " + prefix + "? " + check2);
	}

}
