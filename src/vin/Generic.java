package vin;

import java.util.List;

public class Generic {
	public  void printValue(List<? extends Number>value) {
		System.out.println("int ::" + value);
	}
}
