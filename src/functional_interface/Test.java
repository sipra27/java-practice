package functional_interface;

public class Test {
	public static void main(String[] args) {
		/** Consumer<Integer> consumer = (Integer n) -> {
			if (n%2 == 0) {
				System.out.println(n + " is even.");
			}
			else {
				System.out.println(n + " is odd.");
			}
		};
		consumer.accept(5); 
		
		Supplier<Integer> supplier = () -> {
			return 10;
		};
		System.out.println(supplier.get()); 
		
		Function<Float, Double> function = (Float m) -> {
			 return (double) (m*10); //wrapper class;
		};
		System.out.println(function.apply(3.0f)); 
		
		Predicate<Integer> predicate = (Integer p) -> {
			if (p%2 == 0) {
				return true;			
				}
			else {
				return false;
			}
		};
		System.out.println(predicate.test(8)); **/
		
		Calculator addition = (a,b) -> a+b;
		Calculator substraction = (a,b) -> a-b;
		Calculator multiplication = (a,b) -> a*b;
		Calculator division = (a,b) -> {
			if (b!=0) {
				return a/b;
			}
			else {
				return 0;
			}
		};
		System.out.println(addition.calculate(4, 5));
		
		StringOperation uppercase = (str) -> str.toUpperCase();
		// StringOperation reverse = (str) -> 
		
		
		
		
		
		
	}
}
