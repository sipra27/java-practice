package Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MyStream {
	public static void main(String[] args) {
		//how to create stream
		/** List<Integer> list = new ArrayList();  //1
		list.add(1);
		list.add(2);
		Stream<Integer> listStream = list.stream();
		
		Integer[] arr = {1,3,9,0,4};   //2
		Stream<Integer> arrayStream = Arrays.stream(arr);
		
		Stream<Integer> arrStream = Stream.of(1,3,9,0,4,3,4);   //3
		
		Stream.iterate(0, (n) -> n+5).limit(10);   //4
		
		//Intermediate Operations
		List<Integer> arr1 = arrayStream.filter((n) -> (n%2 != 0)).collect(Collectors.toList());   //1. filter
		for(Integer array : arr1) {
			// System.out.println(array);
		}
		
		List<String> names = new ArrayList();   //2. maps
		names.add("Vinit");
		names.add("Ankita");
		Stream<String> namesStream = names.stream();
		List<String> names1 = namesStream.map((data) -> data.toUpperCase()).collect(Collectors.toList());
		for(String name : names1) {
			// System.out.println(name); 
			
		
		List<List<String>> person = new ArrayList();   //3. flat map
		person.add(List.of("Gullu", "Gunnu"));
		person.add(List.of("Anvi", "Tuhi"));
		Stream<List<String>> personName = person.stream();
		List<String> person1 = personName.flatMap((data) -> data.stream()).collect(Collectors.toList());
//		for(String per : person1) {
//			System.out.println(per);
//		}
		printList(person1);  
		
		Stream<Integer> arrStream1 = Stream.of(1,3,9,0,4,3,4); 
		List<Integer> distinctList = arrStream1.distinct().collect(Collectors.toList());
		printList(distinctList);
	//	System.out.println(arrStream1.reduce((a,b) -> a+b).get());   //4. reduce (after reduce, there is not stream operation because it doesn't return stream)
		**/
		
		Stream<Integer> stream = Stream.iterate(0, (n) -> n+1).limit(10000000);
		List<Integer> numList = stream.collect(Collectors.toList());
		
		long startTime = System.currentTimeMillis();
		Stream<Integer> serial = numList.stream();
		System.out.println(serial.reduce((a,b) -> (a+b)).get());
		
		System.out.println(System.currentTimeMillis() - startTime);
						
		}	
	
	
	public static <T> void printList(List<T> a) {
		Stream<T> listStream = a.parallelStream();
        listStream.peek((n) -> System.out.println(n)).collect(Collectors.toList()); 
		//listStream.forEach((n)-> System.out.println(n));
		/** for(T b : a) {
			System.out.println(b);
		} **/
		
        
	}

}
