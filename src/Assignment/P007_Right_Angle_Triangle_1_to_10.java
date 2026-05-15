package Assignment;

public class P007_Right_Angle_Triangle_1_to_10 {
	public static void main(String[] args) {
		int num = 1;
		for(int i = 1; i<5; i++) {
			for(int j = 0; j<i; j++) {
				System.out.print(num++ +" ");
			}
			System.out.println();
		}
	}

}
