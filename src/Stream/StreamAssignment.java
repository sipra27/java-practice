package Stream;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import vin.Person;

public class StreamAssignment {
	public static void main(String[] args) {
		//Problem 1
		List<Person> persons = new ArrayList();
		persons.add(new Person("Vinit", 30, "Bihar"));
		persons.add(new Person("Vinit", 30, "Bihar"));
		persons.add(new Person("Vinit", 30, "Bihar"));
		persons.add(new Person("Ankita", 25, "Punjab"));
		persons.add(new Person("Ankita", 25, "Punjab"));
		persons.add(new Person("Anvi", 1, "Uttar Pradesh"));
		Map<String, Integer> personName = new HashMap();
		
		Iterator<Person> itr = persons.iterator();
		while(itr.hasNext()) {
			Person n = itr.next();
			if(personName.containsKey(n.getName())) {
				Integer count = personName.get(n.getName());
				count = count+1;
				personName.put(n.getName(), count);
			}
			else {
				personName.put(n.getName(), 1);
			}
		}
		for (Entry<String, Integer> set : personName.entrySet()) {
			System.out.println(set.getKey() + " " + set.getValue());
		}
		
		//Problem 2
		Stream<Person> person1 = persons.stream();
		List<Person> person2 = person1.filter(n -> n.getName().startsWith("V")).collect(Collectors.toList());
		for(Person per:person2) {
			System.out.println(per.getName() + " " + per.getAge() + " " + per.getState());
		}
		
		//Problem 3
		Stream<Integer> squareNumber = Stream.of(2, 5, 8, 3, 4);
		List<Integer> square = squareNumber.map(n -> (n*n)).collect(Collectors.toList());
	    for(Integer n1:square) {
	    	System.out.println(n1);
	    }
	}

}
