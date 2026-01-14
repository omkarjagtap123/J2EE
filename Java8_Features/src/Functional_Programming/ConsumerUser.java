package Functional_Programming;

public class ConsumerUser {

	public static void main(String[] args) {

		Consumer<Integer> obj1 = (a)->{ System.out.println(a); };
	    obj1.accept(10);
	    
	    Consumer<String> obj2 = (s)->{ System.out.println("Hello "+s); };
	    obj2.accept("Java");
	    
	    Consumer<Float> obj3 = (f)->{ System.out.println(f); };
	    obj3.accept(40.2f);
	    
	    Employee e1  = new Employee(20, "Ram");
	    Consumer<Employee> obj4 = (e)->{ System.out.println("Id: "+e.getId()+ " Name: "+e.getName()); };
	    obj4.accept(e1);
	    
	    
	}

}
