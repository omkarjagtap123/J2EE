
public class MusicAppUser {

	public static void main(String[] args) {
		
//		MusicAppPlay m1 = new MusicAppPlay();
//		Thread t1 = new Thread(m1);
//		t1.start();
//		
//		MusicAppStop m2 = new MusicAppStop();
//		Thread t2 = new Thread(m2);
//		t2.start();
		
		Runnable r1 = ()->{
			for(int i=0; i<=5; i++)
			{
				System.out.println("stop");
			}
		};
		
		
		Runnable r2 = ()->{
			for(int i=0; i<=5; i++)
			{
				System.out.println("Play");
			}
		};
		
		Thread t3 = new Thread(r1);
		t3.start();
		
		Thread t4 = new Thread(r2);
		t4.start();
		
	}
}
