package StreamProgram;

import java.util.ArrayList;
import java.util.stream.Stream;

public class Program1 {
	// 1. Print all even numbers from a list.
	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		al.add(22);
		al.add(10);
		al.add(67);
		al.add(101);
		al.add(45);
		al.stream().filter(i->i%2==0).forEach(System.out::println);
	}

}
