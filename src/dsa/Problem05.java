package dsa;

public class Problem05 {
	public static void main(String[] args) {
		Character ch ='*';
		int n=4;
		for (int i=0; i<n; i++) {
			for (int j=0; j<=i; j++) {
				if (j<i) {
					System.out.print(' ');
				}
				else {
					System.out.print(ch);
				}
			}
			System.out.println();
		}
		
	}

}
