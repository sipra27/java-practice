package dsa;

public class ReverseNumber {
	public static void reverseNumber (int num) {
		int temp = num;
		int rev = 0;
		while (temp > 0) {
				int digit = temp % 10; 
				rev = rev*10 + digit; 
				temp = temp/10;
			}
		
		System.out.println("Reverse of " + num + " is " + rev);
	}
}
