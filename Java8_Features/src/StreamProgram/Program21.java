package StreamProgram;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Program21 {
public static void main(String[] args) {
	
	// 21. Filter names with more than 4 characters.
	ArrayList<String> al = new ArrayList<String>();
	al.add("OMKAR");
	al.add("VIRAT");
	al.add("DHONi");
	al.add("ram");
	al.add("HP");
	
	List<String> res = al.stream().filter(i-> i.length()>4).collect(Collectors.toList());
	System.out.println(res);
	
}
}
