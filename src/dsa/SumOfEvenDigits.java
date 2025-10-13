package dsa;

public class SumOfEvenDigits {
	public static int evenDigitsSum (int num) {
		int sum = 0;
		int digit;
		while (num >0) {
			digit = num % 10;
			if (digit%2 == 0) {
				sum = sum + digit;
			}
			num = num/10;
		}
		return sum;		
	}
}
