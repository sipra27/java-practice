package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import vin.Person;

public class MyMap {
	public static void main(String[] args) {
		/** List<Person> personList = new ArrayList();
		personList.add(new Person("Vinit", 30, "Bihar"));
		personList.add(new Person("Sipra", 25, "Punjab"));
		personList.add(new Person("Gullu", 1, "Bangalore"));
		
		Map<String, Person> personMap = new HashMap();

		Iterator itr = personList.iterator();
		while(itr.hasNext()) {
			Person p = (Person) itr.next();
			personMap.put(p.getName(), p);
		}
		
		personMap.get("Vinit");  **/
		
		List<Integer> numberList = new ArrayList();
		numberList.add(2);
		numberList.add(2);
		numberList.add(2);
		numberList.add(2);
		numberList.add(2);
		numberList.add(5);
		numberList.add(5);
		numberList.add(5);
		numberList.add(7);
		numberList.add(7);
		
		Map<Integer, Integer> numberMap = new HashMap();
		//(Map<Key, Value>)
		
		Iterator itr = numberList.iterator();
		while(itr.hasNext()) {
			Integer n = (Integer) itr.next();
			
			if (numberMap.containsKey(n)) {
				int count = numberMap.get(n);
				count = count +1;
				numberMap.put(n, count);
			}
			else {
				numberMap.put(n, 1);
			}
		} 
/**		System.out.println(numberMap.get(5));
		System.out.println(numberMap.getOrDefault(1, 0));      **/
		
		Collection<Integer> set = numberMap.values();
		/** Iterator itr1 = set.iterator();   //first method to print data in map
		while(itr1.hasNext()) {
			System.out.println(itr1.next());
		}  **/
		Set<Integer> keys = numberMap.keySet();  //another method to print data in map (for-each loop)
		for(Integer data : keys) {
			System.out.println("key = " + data + " value = " + numberMap.get(data));
		}
		
		//third method to print in map (for-each loop)
		for(Entry<Integer, Integer> entry : numberMap.entrySet()) {
			System.out.println("key = " + entry.getKey() + " value = " + entry.getValue());
			

		}	
	}			
}
