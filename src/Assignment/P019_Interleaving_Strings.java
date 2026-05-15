package Assignment;

import java.util.HashSet;
import java.util.Set;

public class P019_Interleaving_Strings {
    
    public static void main(String[] args) {
        String str1 = "WX";
        String str2 = "YZ";
        
        System.out.println("The given strings are: " + str1 + " " + str2);
        
        // Using a HashSet to store unique interleavings
        Set<String> interleavings = new HashSet<>();
        
        // Start the recursive process with an empty result string
        findInterleavings("", str1, str2, interleavings);
        
        System.out.print("The interleaving strings are: ");
        for (String s : interleavings) {
            System.out.print(s + " ");
        }
    }

    /**
     * Recursive method to find all interleavings
     * @param res The current interleaved string being built
     * @param P The remaining characters of the first string
     * @param Q The remaining characters of the second string
     * @param out The Set collecting all final interleavings
     */
    public static void findInterleavings(String res, String P, String Q, Set<String> out) {
        // Base Case: If both strings are empty, the current result is complete
        if (P.length() == 0 && Q.length() == 0) {
            out.add(res);
            return;
        }
        
        // Choice 1: Take the first character from string P
        if (P.length() > 0) {
            findInterleavings(res + P.charAt(0), P.substring(1), Q, out);
        }
        
        // Choice 2: Take the first character from string Q
        if (Q.length() > 0) {
            findInterleavings(res + Q.charAt(0), P, Q.substring(1), out);
        }
    }
}