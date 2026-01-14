package Stream;

import java.util.ArrayList;
import java.util.function.Consumer;

public class Stream {

private ArrayList<Integer> al;
	
	private Stream(ArrayList<Integer> al)
	{
		this.al = al;
	}
	
	public static Stream of(ArrayList<Integer> al)
	{
		return new Stream(al);
	}
	
	public Stream filter(Predicate<Integer> p)
	{
		ArrayList<Integer> res = new ArrayList<Integer>();
		for(int i : al)
		{
			if(p.test(i))
				{
				res.add(i);
				}
		}
		return new Stream(res);
	}
	
	public Stream map(Function<Integer,Integer> fun)
	{
		ArrayList<Integer> res = new ArrayList<Integer>();
				
		for(int i : al)
		{
			res.add(fun.apply(i));
		}
		return new Stream(res);
	}
	
	public void forEach(Consumer<Integer> c)
	{
		for(int i : al)
		{
			c.accept(i);
		}
	}
}
