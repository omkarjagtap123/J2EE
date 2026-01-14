package Stream;

import java.util.ArrayList;
import java.util.function.Consumer;

public class StreamForFunction {

	private ArrayList<Integer> al;
	
	private StreamForFunction(ArrayList<Integer> al)
	{
		this.al = al;
		
	}
	
	public static StreamForFunction of(ArrayList<Integer> al)
	{
		return new StreamForFunction(al);
	}
	
	public StreamForFunction map(Function<Integer,Integer> fun)
	{
		ArrayList<Integer> res = new ArrayList<Integer>();
				
		for(int i : al)
		{
			res.add(fun.apply(i));
		}
		return new StreamForFunction(res);
	}
	
	public void forEach(Consumer<Integer> c)
	{
		for(int i : al)
		{
			c.accept(i);
		}
	}
}
