package Interface;

public interface Animal {

	void fly();
	default void speak() {
		System.out.println("speaking");
	}
}
