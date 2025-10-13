package vin;

public class Car extends Vehicle {
	@Override
	public void applyBrake() {
		System.out.println("applying brake for car");
		applyHorn();
	}
	
	public void applyHorn() {
		System.out.println("applying horn for car");
	}
}
