package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Assignment {
	public static void main(String[] args) {
		//Problem1
		List<Integer> number = new ArrayList();
		number.add(6);
		number.add(3);
		number.add(9);
		number.add(4);
		number.add(7);
		number.add(5);
		List<Integer> number1 = new ArrayList();
		number1.add(1);
		number1.add(7);
		number1.add(5);
		List<Integer> list3 = removeList(number, number1);
		printList(list3);
	}
		/** int num = 6;
		System.out.println("List contains " + num + " : " + number.contains(num));
		
	
			System.out.println(findNumber(number, num));
	 }
	
	private static boolean findNumber(List<Integer> list, int target) {
		Iterator<Integer> itr = list.iterator();
		boolean found = false;
		while(itr.hasNext()) {
			int val = itr.next();
			if (target == val) {
				found = true;
				break;
			}
	   	}
		return found; 
	
	//Problem2
		
	private static List<Integer> mergeList(List<Integer> list1, List<Integer>list2) {
		list1.addAll(list2);
		return list1;
	}
	private static void printList(List<Integer> number) {
		Iterator<Integer> itr= number.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}      **/
	
	//Problem3	
	
	private static List<Integer> removeList(List<Integer> list1, List<Integer> list2) {
		list1.removeAll(list2);
		return list1;
	}
	private static void printList(List<Integer> number) {
		Iterator<Integer> itr= number.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
  }
