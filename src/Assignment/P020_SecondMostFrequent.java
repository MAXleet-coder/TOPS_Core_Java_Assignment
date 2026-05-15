package Assignment;

public class P020_SecondMostFrequent {
public static void main(String[] args) {
	String str = "successes";
	int[] ctr = new int[256];
	
	for(int i = 0; i<str.length(); i++) {
		ctr[str.charAt(i)]++;
	}
	
	int first = 0;
	int second = 0;
	
	for(int i = 0; i<256; i++) {
		if(ctr[i] > ctr[first]) {
			second = first;
			first = i;
		}
		
		else if(ctr[i] > ctr[second] && ctr[i] != ctr[first]) {
			second = i;
		}
	}
	
	if(second != 0) {
		System.out.println("The second most frequent char in the string is: "+(char)second);
	}
	else {
		System.out.println("There is no second most frequent character.");
	}
}
}
