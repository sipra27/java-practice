package dsa;

import vin.Constants;
import vin.DayOfWeek;

public class DigitCount {
	
	public static void digitsCommon (int num) {
		int temp = num;
		int count = 0;
		while (temp > 0) {
				count = count + 1; 
				temp = temp/10;
			}
		
		
		System.out.println("Digit count of " + num + " is " + count);
   }
	
	public static int getDayCount(String day) {
		if(day.equals(DayOfWeek.SUNDAY.getValue())) {
			return 2;
		}
		
		return 0;
	} 
}
