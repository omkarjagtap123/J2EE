 package HigherOrderFunction;

public class PredicateImpDriver {

	public static void main(String[] args) {
		
		int a = 20;
		Predicate<Integer> p1 = (x)->{ return x%2==0;};
		new PredicateImp().m1hof(a, p1);
		

	}

}
