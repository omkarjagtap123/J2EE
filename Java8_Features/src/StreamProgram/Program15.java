package StreamProgram;

import java.util.ArrayList;
import java.util.Optional;

public class Program15 {
// 15. Find the minimum value from a list.
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(22);
		al.add(10);
		al.add(-67);
		al.add(101);
		al.add(45);
		al.add(-8);
		//Two way to find minimum from list
		//1st way by using max()
		Optional<Integer> res1 = al.stream().max((a,b)->(b-a));
		System.out.println(res1.get());
		//2nd way by using min()
		Optional<Integer> res2 = al.stream().min((a,b)->(a-b));
		System.out.println(res2.get());
	}
}
