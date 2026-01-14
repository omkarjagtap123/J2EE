
public class MusicThread1 extends Thread{

	Music m;
	
	MusicThread1(Music m)
	{
		this.m=m;
	}
	
	@Override
	public void run() {
		
		m.play();
	}
}
