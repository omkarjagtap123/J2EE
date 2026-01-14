
public class MusicThread2 extends Thread{

	Music m;
	
	MusicThread2(Music m)
	{
		this.m=m;
	}
	@Override
	public void run() {
		m.stop();
	}
	
}
