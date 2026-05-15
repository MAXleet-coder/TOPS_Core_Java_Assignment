package Assignment;

public class P016_Compare_String_to_a_Character_Sequence {
	public static void main(String[] args) {
		String str1 = "topsint.com";
		String str2 = "Topsint.com";
		CharSequence cs = "topsint.com";
		
		System.out.println("Comparing " + str1 + " and " + cs + ": " + str1.contentEquals(cs));
        System.out.println("Comparing " + str2 + " and " + cs + ": " + str2.contentEquals(cs));
		
	}
}
