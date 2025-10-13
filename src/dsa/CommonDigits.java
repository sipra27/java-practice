package dsa;

public class CommonDigits {
	public static void digitsCommon (int num1, int num2) {
		System.out.println("Executing method");
		int digit1, digit2;
		//139, 514;
		int temp1 = num1;
		while (temp1 > 0) {
				digit1 = temp1 % 10; 
				int temp2=num2;
				while (temp2 > 0) {
					digit2 = temp2 % 10;
					if(digit2 == digit1) {
						System.out.println("Common Digits of " + num1 + " & " + num2 + " is " + digit2);
					}
					temp2 = temp2/10;
				}
				temp1 = temp1/10;
		}
  }
}

