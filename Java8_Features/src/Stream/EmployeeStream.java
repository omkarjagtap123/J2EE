package Stream;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
public class EmployeeStream {

	private ArrayList<Employee> al;
	
	private EmployeeStream(ArrayList<Employee> al)
	{
		this.al = al;
	}
	
	public static EmployeeStream of(ArrayList<Employee> al)
	{
		return new EmployeeStream(al);
	}
	
	public EmployeeStream filter(Predicate<Employee> p)
	{
		ArrayList<Employee> res = new ArrayList<Employee>();
		for(Employee i : al)
		{
			if(p.test(i))
				{
				res.add(i);
				}
		}
		return new EmployeeStream(res);
	}
	
	public EmployeeStream map(Function<Employee,Employee> fun)
	{
		ArrayList<Employee> res = new ArrayList<Employee>();
				
		for(Employee i : al)
		{
			res.add(fun.apply(i));
		}
		return new EmployeeStream(res);
	}
	
	public void forEach(Consumer<Employee> c)
	{
		for(Employee i : al)
		{
			c.accept(i);
		}
	}
	

	
}
