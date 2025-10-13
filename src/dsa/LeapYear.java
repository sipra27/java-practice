package dsa;

public class LeapYear {
	public static boolean isLeapYear(int y) {
		if(y % 400 == 0) {
			return true;
		}
		else if(y % 4 == 0 && y % 100 != 0) {
			return true;
		}
		else {
			return false;
		}
	}
}
