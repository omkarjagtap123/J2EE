package Stream;

import java.util.ArrayList;

public class StreamDemoUser {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		
		StreamDemo.of(al).forEach(i->{System.out.println(i);});
		
		StreamDemo.of(al).forEach(i->{System.out.println(i*2);});
		
	}
}
  