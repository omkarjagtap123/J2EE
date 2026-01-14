
public class Music {

//	public  void play()
//	{
//		synchronized(this) {
//		for(int i=0 ; i<=5;i++)
//		{
//			System.out.println("play");
//		}
//		
//		}
//	}
	public static void play()
	{
		synchronized(Music.class) {
		for(int i=0 ; i<=5;i++)
		{
			System.out.println("play");
		}
		
		}
	}
	
// synchronized block wrt to non static methos
//	public  void stop()
//	{
//		synchronized(this) {
//		for(int i=0 ; i<=5;i++)
//		{
//			System.out.println("stop"
//					+ "");
//		}
//		}
//	}
	public static void stop()
	{
		synchronized(Music.class) {
		for(int i=0 ; i<=5;i++)
		{
			System.out.println("stop");
		}
		
		}
	}
}
