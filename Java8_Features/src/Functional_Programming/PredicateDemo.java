package Functional_Programming;

public class PredicateDemo {

	public Predicate m1()
	{
		Predicate<Integer> p = (a)->{ return a%2==0; };
		return p;
	}
	
	public boolean m2(Predicate p)
	{
		return p.test(89);
	}
}
