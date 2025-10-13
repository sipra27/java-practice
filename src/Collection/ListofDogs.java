package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

import vin.Dog;

public class ListofDogs {
	public static void main(String[] args) {
		//Problem5
		 List<Dog> dogs = new ArrayList();
			dogs.add(0, new Dog(1, "red"));
			dogs.add(1, new Dog(2, "black"));
			dogs.add(2, new Dog(3, "white"));
			dogs.add(3, new Dog(4, "blue"));
			dogs.add(2, new Dog(5, "green"));
		Iterator<Dog> itr = dogs.iterator();
		while(itr.hasNext()) {
			System.out.println("Dog details are: " + itr.next());
		}
		System.out.println(dogs.get(2)); 
		
		//Problem6
		Stack<Dog> stack = new Stack();
		stack.push(new Dog(1, "purple"));
		stack.push(new Dog(2, "pink"));
		stack.push(new Dog(3, "silver"));
		stack.push(new Dog(4, "cream"));
		while(!stack.isEmpty()) {
		System.out.println(stack.pop());
	 }
   }
}
