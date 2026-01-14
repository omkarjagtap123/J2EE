package HigherOrderFunction;

public class FunctionImp {

	public void hof(int[] a,MyFunction func)
	{
		for(int i=0; i<a.length; i++)
		{
			a[i] = func.square(a[i]);
		}
	}
}
