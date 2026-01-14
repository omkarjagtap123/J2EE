package Stream;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(10);
		al.add(20);
		
		 al.stream().distinct().forEach(System.out::println);
		 
		 //Collections.sort()
		 List<Integer> res = al.stream().sorted((a,b)->b-a).toList();
		 System.out.println(res);
	}
}
