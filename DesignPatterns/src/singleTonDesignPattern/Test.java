package singleTonDesignPattern;

//utility class -- which having only static members and constructor is private .

public class Test 
{

	private int a;
	
	private Test()
	{
		
	}
	
	static Test obj;
	
	//factory method --> A method which is used to create object for private constructor 
	
	public static Test getTest()
	{
		if(obj==null)
		{
		obj =  new Test();
		}
		return obj;
	}
	
	public int getA()
	{
		return a;
	}
}
