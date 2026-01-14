package HigherOrderFunction;

public class Demo {

	public static void filter(int[] a, Predicate p)
	{
		for(int i=0; i<a.length; i++) 
		{
			if(p.test(a[i]))
			{
				System.out.println(a[i]);
			}
		}
	}
}
