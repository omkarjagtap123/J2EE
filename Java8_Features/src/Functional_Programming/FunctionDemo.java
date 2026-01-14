package Functional_Programming;

public class FunctionDemo {

	public Function m1()
	{
		Function<String,Integer> f = (i)->{ return i.length(); };
		return f;
	}
	
	public  Object m2(Function f)
	{
		return f.apply("Ramayan");
	}
}
