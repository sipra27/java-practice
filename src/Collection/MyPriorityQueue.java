package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

import vin.Dog;

public class MyPriorityQueue {
	public static void main(String[] args) {
		PriorityQueue<Integer> prior = new PriorityQueue<Integer>((a,b) -> b-a);   //comparator (generally uses in lambda expression)
		prior.add(4);
		prior.add(1);
		prior.add(7);
		prior.add(6);
		//In Queue, by default ascending order
		System.out.println(prior.peek());
		prior.poll();
		prior.add(3);
		System.out.println(prior.peek());
		while (!prior.isEmpty()) {
			int a = prior.remove();
			System.out.println("Elements are: " + a);
		}
		
		List<Integer> list = new ArrayList();
		list.add(4);
		list.add(1);
		list.add(7);
		list.add(6);
		while (!list.isEmpty()) {
			int a = list.removeFirst();
			System.out.println("Elements are: " + a);
		}
		
		PriorityQueue<Dog> queue = new PriorityQueue<Dog>((a,b) -> a.getAge()-b.getAge());
	    queue.offer(new Dog(1,"red"));
	    queue.offer(new Dog(2, "black"));
	    queue.offer(new Dog(3, "white"));
	    queue.offer(new Dog(4, "blue"));
	    
	    while (!queue.isEmpty()) {
	        Dog d = queue.poll();
	    	System.out.println("Dogs are sorted by color: " + d);
	    }
	    
	}
}

