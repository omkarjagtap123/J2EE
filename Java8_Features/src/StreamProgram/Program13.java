package StreamProgram;

import java.util.ArrayList;

public class Program13 {
public static void main(String[] args) {
	//13. Sort the list in descending order.
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(-67);
	al.add(101);
	al.add(45);
	al.add(-8);
	al.stream().sorted((a,b)->b-a).forEach(System.out::println);
}
}
