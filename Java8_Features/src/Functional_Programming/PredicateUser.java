package Functional_Programming;

public class PredicateUser {
	public static void main(String[] args) {
		
//		Predicate obj = (a)->{
//			return true;
//			//return a%2==0;//CTE //The operator % is undefined for the argument type(s) Object, int
//		};
//		System.out.println(obj.apply(10));
		
		Employee e1 = new Employee(11,"Allen");
		Predicate<Employee> obj1 = (a)->{  return a.getName().startsWith("A"); };
		System.out.println(obj1.test(e1));//true
		
		Predicate<Integer> obj2 = (x)-> { return x%2==0; };
		System.out.println(obj2.test(30));//true
		
		Predicate<String> obj3 = (a)->{ return a.contains("a"); };
		System.out.println(obj3.test("No"));//false
		
		Predicate<Character> obj4 = (b)->{ return b.isDigit(b); };
		System.out.println(obj4.test('7'));//true
		
		Predicate<Employee> obj5 = (x)->{ return x.getId()%2==0; };
		System.out.println(obj5.test(e1)); //false
		
		Predicate<Double> obj6 = (z)->{ return z>30.7; };
		System.out.println(obj6.test(29.35)); //false
		
	
	}
}
