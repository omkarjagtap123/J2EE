package StreamProgram;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Program47 {
public static void main(String[] args) {
	
	// 47. Convert list of strings to a single string with Collectors.joining()
	
	ArrayList<String> al = new ArrayList<String>();
	al.add("OMKAR");
	al.add("VIRAT");
	al.add("DHONi");
	al.add("ram");
	al.add("HP");
	
	String res = al.stream().collect(Collectors.joining(" "));
	System.out.println(res);
	
}
}
