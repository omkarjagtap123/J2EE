package singleTonDesignPattern;

public class Samosa {
	
	
	//Lazy instantiation
	//Adv : It saves memory i.e. instance created only when required
	//Drawback : Not thread safe
	
	
	
	private static Samosa samosa;
	
	private Samosa()
	{
		
	}
	
	
	//factory method
	public static Samosa getSamosa()
	{
		if(samosa == null)
		{
		samosa =  new Samosa();
		}
		return samosa;
	}

}
