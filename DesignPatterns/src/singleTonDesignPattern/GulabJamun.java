package singleTonDesignPattern;

public class GulabJamun {

	//Thread-Safe Singleton (Synchronized Method)
	//Adv : Thread safe
	//drawback : Synchronization makes it slower
	
//	In lazy initialization, multiple threads can create multiple instances if they call getGulabJamun() at the same time.
//
//	To fix this, we make the method synchronized.
//
//	This ensures that only one thread at a time can execute getGulabJamun() and create the instance.
//
//	Pros ✅
//
//	Simple to implement.
//
//	Guarantees thread safety.
//
//	Cons ❌
//
//	Synchronization makes it slow, because every call to getGulabJamun() is locked even after the object is created.
	
	private static GulabJamun gulabJamun;
	
	private GulabJamun()
	{
		
	}
	
	public static synchronized GulabJamun getGulabJamun()
	{
		if(gulabJamun == null)
		{
			gulabJamun = new GulabJamun();
		}
		return gulabJamun;
	}
	
}
