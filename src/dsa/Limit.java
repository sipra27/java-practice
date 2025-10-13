package dsa;

public class Limit {
	public static boolean isWithinRange(int n1, int n2, int n3) {
		if(n1<n3 && n3<n2) {
			return true;
		}
		else {
			return false;
		}
	}
}
