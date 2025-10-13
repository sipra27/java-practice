package reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import dsa.Limit;
import dsa.TimeConverter;
import vin.NonStatic;

public class Test {
	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException, InstantiationException, IllegalArgumentException {
	/**	Class tuhi=Class.forName("dsa.Limit");  //1st way
		System.out.println(tuhi.getPackageName());
		Class p = Limit.class;  //2nd way
		Limit limit = new Limit();  //3rd way
		Class q = limit.getClass();
		
		//non-static method
		NonStatic ns = new NonStatic();
		ns.show(10);
		
		
		Class nsClass = NonStatic.class;
		Method m = nsClass.getMethod("show", int.class);
		m.invoke(ns, 10); **/
		Class timeConverter = TimeConverter.class;
		Constructor[] constructors = timeConverter.getDeclaredConstructors();
		for(Constructor ct : constructors) {
			ct.setAccessible(true);
			TimeConverter obj = (TimeConverter) ct.newInstance();
			System.out.println(obj.daysToHrs(10));;
		}
	}

}
