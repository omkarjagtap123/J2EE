package FactoryDesignPattern;

public class ArrayList$Itr implements Iterator1
{

	public static Iterator1 iterator()
	{
		return  new Itr();
	}
	
	@Override
	public boolean hasNext() {
		
		return false;
	}
	
}
