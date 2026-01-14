package Hard;

public class Music {

	public void play()
	{
		synchronized(this) {
			for(int i=1; i<=10; i++)
			{
				System.out.println("play");
			}
		}
		
	}
	
	public void stop()
	{
		synchronized(this) {
			for(int i=1; i<=10; i++)
			{
				System.out.println("stop");
			}
		}
	}
}
