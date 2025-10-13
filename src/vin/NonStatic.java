package vin;

public class NonStatic {
	private int n;
	private static int p;
 public static void write() {
	 System.out.println("This method is non-static method!" + p);
	 
 }
	 void display() {
		System.out.println("This method is non-static method!" + n + p);
	}
	public void show(int a) {
		System.out.println("This is non-static method." + a);
	 }

}
