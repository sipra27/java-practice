package vin;

public class Person {
	private String name;
	private int age;
	private String state;
	public Person(String n, int a, String s) {
		this.name = n;
		this.age = a;
		this.state = s;		
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public String getState() {
		return state;
	}

}

