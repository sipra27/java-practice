package Interface;

public interface Bird extends Animal {
	int num = 4; //by default public static --> member variable
	void fly(); //by default public abstract --> method
	
	default void speak() {
		Animal.super.speak();
		printSpeak();
	}
	
	private void printSpeak() {
		System.out.println("speaking");
	}
	/** public static int eat() { //static method doesn't abstract. static is not overwrite in child class;
	return 2;
	} **/
}
