package singleTonDesignPattern;

public class GulabJamun2 {

//	Double-Checked Locking (Best Practice)
//
//	Improves performance by checking twice before creating the instance.
//
//	First check: outside the synchronized block (fast path).
//
//	Second check: inside the block, before creating the object (ensures only one instance).
//
//	Uses the volatile keyword to prevent issues with instruction reordering.
//
//	Pros ✅
//
//	Thread-safe.
//
//	Faster than synchronized method (locks only when needed).
//
//	Widely used in real projects.
//
//	Cons ❌
//
//	Slightly more complex code.
	
private static GulabJamun2 gulabJamun;
	
	private GulabJamun2()
	{
		
	}
	
	public static synchronized GulabJamun2 getGulabJamun()
	{
		if(gulabJamun == null)
		{
			synchronized(GulabJamun2.class)
			{
			gulabJamun = new GulabJamun2();
			}
		}
		return gulabJamun;
	}
}
/*
Singleton can be broken by Reflection, Serialization, Cloning, and Multithreading.

Solutions:

Reflection → throw exception in constructor OR use Enum.

Serialization → implement readResolve().

Cloning → override clone() to throw exception.

Multithreading → use synchronized/double-checked locking/inner static class.

Enum Singleton is the ultimate solution.
*/