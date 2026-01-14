package Functional_Programming;

public class FunctionDriver {

	public static void main(String[] args) {


			Function<String,String> f1 = (t)-> { return   "omkar " + t; };
			
			System.out.println(f1.apply("Jagtap "));//Omkar Jagtap  
			
	
			Function<String,Integer> f2 = (t)-> { return t.length() ; };
			System.out.println(f2.apply("Omkar"));//5
			
			Employee e = new Employee(10, "Ram");
			Function<Employee,Boolean> f3 = (e1)->{ return e.getId()>20; };
			System.out.println(f3.apply(e));//false
			
			Function<Employee,Integer> f4 = (e1)->{ return e.getName().length(); };
			System.out.println(f4.apply(e));//3
			
			
	}
	

}
