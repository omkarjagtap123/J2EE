package Stream;

import java.util.ArrayList;
import java.util.function.Consumer;

public class StreamForPredicate {

	
	private ArrayList<Integer> al;
	
	private StreamForPredicate(ArrayList<Integer> al)
	{
		this.al = al;
	}
	
	public static StreamForPredicate of(ArrayList<Integer> al)
	{
		return new StreamForPredicate(al);
	}
	
	public StreamForPredicate filter(Predicate<Integer> p)
	{
		ArrayList<Integer> res = new ArrayList<Integer>();
		for(int i : al)
		{
			if(p.test(i))
				{
				res.add(i);
				}
		}
		return new StreamForPredicate(res);
	}
	
	public void forEach(Consumer<Integer> c)
	{
		for(int i : al)
		{
			c.accept(i);
		}
	}
}