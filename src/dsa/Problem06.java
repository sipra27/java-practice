package dsa;

public class Problem06 {
	public static void main(String[] args) {
		Character ch = '*';
		int row=5, col=3;
		for (int i=0; i<row; i++) {
			if(i%2 != 0) {
				System.out.println();
				continue;
			}
			for (int j=0; j<col; j++) {
					System.out.print(ch);
			}
			System.out.println();
		}
	}
			
}
	