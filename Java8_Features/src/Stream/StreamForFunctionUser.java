package Stream;

import java.util.ArrayList;

public class StreamForFunctionUser {
public static void main(String[] args) {
	
	ArrayList<Integer> al = new ArrayList<Integer>();
	al.add(10);
	al.add(20);
	al.add(30);
	al.add(40);
	al.add(9);
	al.add(33);
	
	Function<Integer,Integer> f = (i)->{return i*2;};
	StreamForFunction.of(al).map(f).forEach(System.out::println);
	
	System.out.println();
	
	StreamForFunction.of(al).map(i->i/2).forEach(System.out::println);
	
	System.out.println();
	Stream.of(al).filter(i->i%2==0).map(i->i*2).forEach(System.out::println);
	
	//for condition check use filter method.
	//for modification in list use map method.
}
}
