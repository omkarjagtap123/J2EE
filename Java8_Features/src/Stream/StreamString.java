package Stream;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
public class StreamString {

	private ArrayList<String> al;
	
	private StreamString(ArrayList<String> al)
	{
		this.al = al;
	}
	
	public static StreamString of(ArrayList<String> al)
	{
		return new StreamString(al);
	}
	
	public StreamString filter(Predicate<String> p)
	{
		ArrayList<String> res = new ArrayList<String>();
		for(String i : al)
		{
			if(p.test(i))
				{
				res.add(i);
				}
		}
		return new StreamString(res);
	}
	
	public StreamString map(Function<String,String> fun)
	{
		ArrayList<String> res = new ArrayList<String>();
				
		for(String i : al)
		{
			res.add(fun.apply(i));
		}
		return new StreamString(res);
	}
	
	public void forEach(Consumer<String> c)
	{
		for(String i : al)
		{
			c.accept(i);
		}
	}
	

	
}
