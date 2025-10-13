package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import vin.Dog;

public class Test {
	public static void main(String[] args) {
		List<Dog> dogType = new ArrayList<Dog>();
		Dog dog1 = new Dog(10, "white");
		Dog dog2 = new Dog(5, "brown");
		Dog dog3 = new Dog(8, "black");
		dogType.add(dog1);
		dogType.add(dog2);
		dogType.add(dog3);	
		/** Iterator<Dog> itr = dogType.iterator();
		while (itr.hasNext()) {
			Dog d = itr.next();
			System.out.println(d.getAge() + " " + d.getColor());
		}
		Collections.sort(dogType);
		Iterator<Dog> itr1 = dogType.iterator();
		while (itr1.hasNext()) {
			Dog d = itr1.next();
			System.out.println(d.getAge() + " " + d.getColor());
		} **/
		
		System.out.println(dog1.compareTo(dog2));
		
	}
}
