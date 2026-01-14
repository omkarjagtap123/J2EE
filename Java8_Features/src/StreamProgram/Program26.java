package StreamProgram;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Program26 {
public static void main(String[] args) {
	// 26. Count frequency of each element
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(-67);
	al.add(101);
	al.add(45);
	al.add(10);
	al.add(45);
	
	System.out.println(al.stream().collect(Collectors.groupingBy(i->i,Collectors.counting())));
}
}
