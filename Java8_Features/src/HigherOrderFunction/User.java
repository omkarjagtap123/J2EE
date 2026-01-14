package HigherOrderFunction;

import java.util.ArrayList;

public class User {

	public static void main(String[] args) {
		
		int[] a = { 1,3,6  };
		
		Predicate<Integer> p  = (i)-> { return i%2==0; };
		Demo.filter(a, p);

		
		ArrayList<Integer> b1 = new ArrayList<>();
		b1.add(10);
		b1.add(11);
		b1.add(13);
		b1.add(5);
		b1.add(10);
		System.out.println(b1);
		
		for(int i =0 ; i < b1.size(); i++)
		{
			int l = b1.get(i);
			if(l==10)
			{
				b1.remove(b1.get(i));
			}
		}
		
		
		//b1.remove(Integer.valueOf(10));
		
		System.out.println(b1);
		
		b1.removeIf( (i)-> { return i == 10; } );
		
		System.out.println(b1);
		
	}
}
