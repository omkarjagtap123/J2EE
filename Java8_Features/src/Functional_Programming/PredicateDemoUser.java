package Functional_Programming;

public class PredicateDemoUser {
public static void main(String[] args) {
	
	PredicateDemo obj = new PredicateDemo();
	Predicate p1 = obj.m1();
	
	System.out.println(obj.m1().test(10));//true
	
	System.out.println(obj.m1().test(29));//false
	
	System.out.println(obj.m2(p1));//false

}
}
