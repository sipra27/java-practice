package dsa;

public class SwitchExample {
	public static void main(String[] args) {
		try {
			switchTest('/', 6, 1);
		}
		catch (InvalidNumberException e1) {
			System.out.println("Vinit " + e1.getMessage());
		}
		catch (InvalidOperatorException e) {
			// TODO Auto-generated catch block
			System.out.println("Ankita " + e.getMessage());
		} finally {
			System.out.println("Finally called exception");
		}
	
		
	}

private static void switchTest(char operator, int num1, int num2) throws InvalidNumberException, InvalidOperatorException {
		
		int result = 0;
		switch(operator) {
		case '+' :
			result = num1 + num2;
			break;
			
		case '-' : 
		case '*' :	
			result = num1 - num2;
			break;
		
		case '/' :
			if(num2 == 0) {
			throw new InvalidNumberException("Can't able to do division..");
			}
			result = num1/num2;
			break;
			
		default : 
			throw new InvalidOperatorException("No valid operator found..");
		}
	}

}
