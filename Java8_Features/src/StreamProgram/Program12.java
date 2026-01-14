package StreamProgram;

import java.util.ArrayList;

public class Program12 {
public static void main(String[] args) {
	// 12. Sort the list in ascending order
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(-67);
	al.add(101);
	al.add(45);
	al.add(-8);
	al.stream().sorted().forEach(System.out::println);
}
}
