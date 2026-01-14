package Hard;

public class ImageThread1 extends Thread{
	
	File f;
	String data;
	
	public ImageThread1(File f,String data) {
		this.data=data;
		this.f=f;
	}
	
	@Override
	public void run() {
		f.print(data);
	}

}
