package dsa;

public class Problem03 {
	public static void main(String[] args) {
		Character ch = '*';
		int row=3, col=5;
		int mid = col/2;
		for (int i=0; i< row; i++) {
			for (int j=0; j<col; j++) {
			if (j== (mid-i) || j== (mid+i)) {
				System.out.print(ch);
			}
			else {
				System.out.print(' ');
			}
		}
			System.out.println();
	}
}
}
