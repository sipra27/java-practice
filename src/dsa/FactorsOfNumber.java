package dsa;

public class FactorsOfNumber {
	public static void factorsOfNumber(int n) {
		int n1;
		for (int i=1; i<=n; i++) {
			if(n%i == 0) {
				System.out.println("Factors of " + n + " are " + i);
			}
		}
	}
}
