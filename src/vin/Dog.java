package vin;

public class Dog implements Animal, Comparable {
	
	
	private int age;
	
	private String color;
	
	public Dog(int age, String color) {
		super();
		this.age = age;
		this.color = color;
	}

	public int getAge() {
		return this.age;
	}
	
	public String getColor() {
		return this.color;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public void setColor(String color) {
		this.color = color;
	}

	@Override
	public void bark() {
		System.out.println("bhaiu  Bhau a");	
	}

	@Override  //Comparable
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		Dog target= (Dog) o; //Casting
		return color.compareTo(target.color);
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "age:: " + this.age + " color :: " + this.color;
	}
	
	
	
	
	
}