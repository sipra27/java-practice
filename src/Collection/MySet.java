package Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MySet {
	public static void main(String[] args) {
		Set<Integer> set = new HashSet();  //set entries (gives unique o/p of entries)
		set.add(4);
		set.add(2);
		set.add(9);
		set.add(4);
		set.add(4);
		set.add(9);
		for(Integer data : set) {
			System.out.println(data);
		}
		System.out.println(" ");

		List<Integer> list = new ArrayList();  //list entries (gives all entries as o/p)
		list.add(1);
		list.add(2);
		list.add(2);
		list.add(2);
		for(Integer data : list) {
			System.out.println(data);
		}
		System.out.println(" ");
		
		Set<Integer> set1 = Set.copyOf(list);  //convert list to set
		for(Integer data : set1) {
			System.out.println(data);
		}
	}

}
