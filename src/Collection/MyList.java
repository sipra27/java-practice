package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MyList {

public static void main(String[] args) {
	int[] arr = new int[4];
	arr[0] = 1;
	arr[1]=2;	
	int[] myarr = {1,2,3,4,5};
	
	List<Integer> list = new ArrayList();
	list.add(1);
	list.add(2);
	
	
	Iterator<Integer> itr = list.iterator();
	while(itr.hasNext()) {
		System.out.print(itr.next() + " ");
	}
	System.out.println();

	for(int i=0;i< list.size();i++) {
		System.out.print(list.get(i) + " ");
	}
	
	System.out.println();
	list.forEach((Integer val) -> System.out.print(val + " "));
	
}
}


