package singleTonDesignPattern;

public class Jalebi {

	//Early/Eager instantiation
	//It is simple and thread safe
	//Drawback - Instance created even if not used 
	
	private static Jalebi jalebi = new Jalebi();
	
	private Jalebi()
	{
		
	}
	
	public static Jalebi getJalebi()
	{
		return jalebi;
	}
}
