package StreamProgram;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Program34 {
public static void main(String[] args) {
	// 34. Collect result into a Set instead of List
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(-67);
	al.add(101);
	al.add(45);
	al.add(10);
	al.add(45);
	
	Set<Integer> res =  al.stream().collect(Collectors.toSet());
	System.out.println(res);
}
}
