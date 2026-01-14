package generics;

import java.util.ArrayList;
import java.util.List;

public class Demo {

	//wild card generics 
	public static void print(List<?> l)
	{
		for(Object i:l)
		{
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		print(al);
		
		ArrayList<Double> al1 = new ArrayList<Double>();
		al1.add(10.0);
		print(al1);
		
		ArrayList<Long> al2 = new ArrayList<Long>();
		al2.add(90l);
		print(al2);
		
		ArrayList<String> al3 = new ArrayList<String>();
		al3.add("hello");
		print(al3);
		
	}

}
