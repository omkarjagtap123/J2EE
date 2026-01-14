package StreamProgram;

import java.util.ArrayList;
import java.util.Optional;

public class Program14 {
public static void main(String[] args) {
	//14. Find the maximum value from a list.
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(-67);
	al.add(101);
	al.add(45);
	al.add(-8);
	Optional<Integer> a = al.stream().max((i,j)->(i-j));
	System.out.println(a.get());
}
}
