package Hard;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ImageThread1User {

	public static void main(String[] args) {
		
		ArrayList<String> al = new ArrayList<String>();
		al.add("a.pdf");
		al.add("b");
		al.add("c");
		al.add("d");
		
		ExecutorService exe =Executors.newFixedThreadPool(2);
		
		File f = new File();
		for(String s : al)
		{
			ImageThread1 t2 = new ImageThread1(f, s);
			exe.submit(t2);
		}
		
		exe.shutdown();
	}
}
