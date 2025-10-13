package dsa;

public class Problem01 {
	public static void main(String[] args) {
		Character ch = '*';
		int n=4;
		for (int i=0; i<n; i++) {
			for (int j=0; j<(n-i); j++) {
					System.out.print(ch);
				}
			System.out.println();
			}
			
		}
	}

