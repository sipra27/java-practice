package vin;

import java.util.List;

import Abstract.Car;
import Interface.Bird;
import Interface.FunctionalInterfaceAnkita;
import dsa.Area;
import dsa.CommonDigits;
import dsa.DigitCount;
import dsa.FactorsOfNumber;
import dsa.FindNumber;
import dsa.GreatestCommonDivisor;
import dsa.LeapYear;
import dsa.Limit;
import dsa.PrimeNumber;
import dsa.ReverseNumber;
import dsa.Sum;
import dsa.SumOfEvenDigits;
import dsa.SwitchExample;
import dsa.TimeConverter;

public class Test {
	
	
	public static void main(String[] args) {
		
//		Dog dog = new Dog(12,"black");
////		Dog dog  = new Dog();
//		System.out.println(dog.getAge());
//		dog.setAge(13);
//		dog.setColor("black");
		
//		System.out.println(dog.getAge());
		
//		Animal dog = new Dog(12, "black");
//		Animal dog = new Cat();
//		dog.bark();
//		
//		Vehicle veh = new Vehicle ();
//		veh.applyBrake();
//		Vehicle car = new Car();
//		car.applyBrake();
		/**
		Student student  = new Student();
		School school = new School(List.of(student));
		School school1 = new School();
		
		//Static.show();
		//NonStatic ns = new NonStatic();
		//ns.display(); 
		J
		CarType car1 = new CarType();
		CarType car2 = new CarType("Tesla", 2025);
		
		CarColor car3 = new CarColor(); 
		
		int hours = TimeConverter.daysToHrs(4);
		System.out.println("Days to hours conversion is: " + hours); 
		
		int n= 6;
		boolean isEven = FindNumber.isEven(n);
		System.out.println(n + " " + "number is even? " + isEven);	
		
		int y= 2020;
		boolean isLeapYear = LeapYear.isLeapYear(y);
		System.out.println(y + " " + "year is leap year? " + isLeapYear); 
		
		int n1= 1; 
		int n2= 3;
		int n3= 5;
		boolean isSumEquals = Sum.isSumEquals(n1, n2, n3);
		System.out.println("Sum of " + n1 + "+" + n2 + " = " + n3 + "? " + isSumEquals); 
		
		int n1= 2; 
		int n2= 6;
		int n3= 7;
		boolean isWithinRange = Limit.isWithinRange(n1, n2, n3);
		System.out.println(n3 + " is within range of " + n1 + " & " + n2 + "? " + isWithinRange); 
		
		int circle = Area.circleArea(5);
		System.out.println("Area of circle is: " + circle);
		int rectangle = Area.rectangleArea(3, 4);
		System.out.println("Area of rectangle is: " + rectangle);
		float triangle= Area.triangleArea(1, 5);
		System.out.println("Area of triangle is: " + triangle);	
		
		int hours = TimeConverter.daysToHrs(4);
		System.out.println("Days to hours conversion is: " + hours); 
		
		int num = 25691;
		int evenDigitsSum = SumOfEvenDigits.evenDigitsSum(num);
		System.out.println("Sum of all even digits in " + num + " is " + evenDigitsSum); 
		
		CommonDigits.digitsCommon(139265, 51486);
		
		int n = 10;
		boolean isPrimeNumber = PrimeNumber.isPrimeNumber(n);
		System.out.println(n + " is prime number? " + isPrimeNumber); 
		
		FactorsOfNumber.factorsOfNumber(72); 
		
		int num1 = 252;
		int num2 = 105;
		int GCD = GreatestCommonDivisor.greatestCommonDivisor(num1, num2);
		System.out.println("Greatest Common Divisor of " + num1 + " & " + num2 + " are " + GCD); 
		
		ReverseNumber.reverseNumber(342);
		
		DigitCount.digitsCommon(1547);
		DigitCount.getDayCount(Constants.SUNDAY); 
		System.out.println(DayOfWeek.WEDNESDAY); 
		
		Print<Integer, Integer> p = new Print<Integer, Integer>();
		p.setValue(35);
		System.out.println(p.getValue());
		p.setAge(21);
		System.out.println(p.getAge());
		
		Print<String, Integer> p1 = new Print<String, Integer>();
		p1.setValue("anvika");
		System.out.println(p1.getValue());
		p1.setAge(44);
		System.out.println(p1.getAge());
		
		**/
		int[] arr = {1,2,4,5};
		int max =-1;
		for(int i=0;i< arr.length;i++) {
			System.out.println(arr[i]);
			max = arr[i]> max ? arr[i] : max;
			
			if(arr[i] > max) {
				max = arr[i];
			} else {
				max = max;
			}
			
		}
		
		Abstract.Car car = new Car() {
			
			@Override
			public int getSeats() {
				// TODO Auto-generated method stub
				return 0;
			}
			
			@Override
			public String getCarName() {
				// TODO Auto-generated method stub
				return null;
			}
		};
		//Anonymous class;
		FunctionalInterfaceAnkita obj = new FunctionalInterfaceAnkita() {
			
			@Override
			public void fly() {
				System.out.println("child");
				
			}
		};
		// Lambda expression in functional Interface;
		FunctionalInterfaceAnkita fia = () -> {
			System.out.println("child");
		};
		fia.fly();
		
		
		
		
		/**
		for (int elm : arr) {
			System.out.println(elm);
			
		}
		
		int index = 0;
		while(index < arr.length) {
			index++;
		}
		
		do {
			System.out.println(arr[index]);
		} while(index < arr.length);**/
	}
}