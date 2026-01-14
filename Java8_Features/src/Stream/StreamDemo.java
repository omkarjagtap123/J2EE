package Stream;

import java.util.ArrayList;
import java.util.function.Consumer;

public class StreamDemo<T> {

	private  ArrayList<T> al ;
	
	private StreamDemo(ArrayList<T> al)
	{
		this.al = al;
	}
	
	public static <T>  StreamDemo<T> of(ArrayList<T> al)
	{
		return new StreamDemo<T>(al);
	}
	
	public void forEach(Consumer<T> c)
	{
		for(T i : al)
		{
			c.accept(i);
		}
	}
}