package StreamProgram;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Demo3 {

	public static void main(String[] args) {
		
		ArrayList<Integer> al1 = new ArrayList();
		al1.add(2);
		al1.add(-1);
		al1.add(15);
		al1.add(-4);
		al1.add(2);
		al1.add(15);
		al1.add(-4);
		al1.add(-1);
		
		System.out.println(al1);

		 System.out.println(al1.stream().collect(Collectors.groupingBy(i->i,Collectors.counting())));

		 
		 System.out.println("\n  Skip first 3 elements and print rest");
		System.out.println( al1.stream().skip(3).toList());

		System.out.println("\n Limit to first 5 elements and print.");
		System.out.println(al1.stream().limit(5).toList());
		
		System.out.println("\n16. Find sum of all numbers in a list");
		int sum=al1.stream().reduce(0,(a,b)->a+b);
		System.out.println(sum);
		
		System.out.println("\n16. Find multiply of all numbers in a list");
		System.out.println(al1.stream().reduce(1,(a,b)->a*b));
		
		
	}

}
