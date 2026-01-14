package Functional_Programming;

public class SupplierDemo {

	public Supplier m1()
	{
		Supplier<String> s1 = ()-> { return "Omkar"; }; 
		return s1;
	}
	
	public String m2(Supplier s)
	{
		return  (String) s.get();
	}
}
