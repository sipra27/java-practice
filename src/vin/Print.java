package vin;

public class Print<T, U extends Number> {
	
	private T value;
	private U age;
	public T getValue() {
		return value;
	}
	
	public void setValue(T value) {
		this.value = value;
	}
	public U getAge() {
		return age;
	}
	public void setAge(U age) {
		this.age = age;
	}
}
