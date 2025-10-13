package Interface;
@FunctionalInterface
public interface FunctionalInterfaceAnkita {
	void fly();
	/** void dance(); // only 1 abstract method in functional interface **/
	default void sing() {      //concrete method;
		//implementation of method;
	}
	public static void speak() {
		//implementation of method;
	}
}
